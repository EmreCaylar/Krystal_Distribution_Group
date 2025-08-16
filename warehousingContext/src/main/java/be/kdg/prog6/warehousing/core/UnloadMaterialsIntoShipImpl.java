package be.kdg.prog6.warehousing.core;

import be.kdg.prog6.warehousing.domain.Seller;
import be.kdg.prog6.warehousing.domain.Warehouse;
import be.kdg.prog6.warehousing.domain.WarehouseActivity;
import be.kdg.prog6.warehousing.domain.exceptions.NoWarehouseExistsException;
import be.kdg.prog6.warehousing.domain.exceptions.NotEnoughMaterialsInWarehouseException;
import be.kdg.prog6.warehousing.events.events.LoadingCompletedEvent;
import be.kdg.prog6.warehousing.events.events.LoadingStatus;
import be.kdg.prog6.warehousing.events.commands.SaleCommand;
import be.kdg.prog6.warehousing.ports.in.UnloadMaterialsIntoShipUseCase;
import be.kdg.prog6.warehousing.ports.out.PublishLoadingResult;
import be.kdg.prog6.warehousing.ports.out.WarehouseActivityCreatePort;
import be.kdg.prog6.warehousing.ports.out.WarehouseLoadPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class UnloadMaterialsIntoShipImpl implements UnloadMaterialsIntoShipUseCase {
    private final WarehouseLoadPort warehouseLoadPort;
    private final List<WarehouseActivityCreatePort> warehouseActivityCreatePort;
    private final PublishLoadingResult publishLoadingResult;


    private static final Logger log = LoggerFactory.getLogger(UnloadMaterialsIntoShipImpl.class);

    public UnloadMaterialsIntoShipImpl(WarehouseLoadPort warehouseLoadPort, List<WarehouseActivityCreatePort> warehouseActivityCreatePort, PublishLoadingResult publishLoadingResult) {
        this.warehouseLoadPort = warehouseLoadPort;
        this.warehouseActivityCreatePort = warehouseActivityCreatePort;
        this.publishLoadingResult = publishLoadingResult;
    }

    @Override
    public void unloadMaterialsIntoShip(SaleCommand eventBody) {
        UUID seller = eventBody.sellerId();
        Seller.SellerUUID sellerUUID = new Seller.SellerUUID(seller);

        List<LoadingStatus> loadingStatuses = new java.util.ArrayList<>(List.of());
        double totalAmountLoaded = 0;
        for (SaleCommand.MaterialLine materialLine : eventBody.materialLines()) {
            List<Warehouse> warehouses = warehouseLoadPort.LoadWarehouseOfIdWithMaterial(sellerUUID, materialLine.material());

            try {
                Optional<Warehouse> warehouseWithHighestStock = warehouses.stream()
                        .max(Comparator.comparingDouble(Warehouse::getCurrentStock));

                if (warehouseWithHighestStock.isEmpty()) {
                    throw new NoWarehouseExistsException("No warehouse found for this seller with the material");
                }

                Warehouse designatedWarehouse = warehouseWithHighestStock.get();

                if (designatedWarehouse.getCurrentStock() < materialLine.amountInTons()) {
                    throw new NotEnoughMaterialsInWarehouseException(
                            "The order requires " + materialLine.amountInTons() +
                                    " but there is only " + designatedWarehouse.getCurrentStock() + " available.");
                }

                WarehouseActivity warehouseActivity = designatedWarehouse.sellStock(materialLine.amountInTons());
                warehouseActivityCreatePort.forEach(port ->
                        port.createWarehouseActivity(designatedWarehouse.getWarehouseId(), warehouseActivity));

                log.info("Created warehouse activity to remove {} from warehouse {}", materialLine.amountInTons(), designatedWarehouse);

                totalAmountLoaded += materialLine.amountInTons();
                loadingStatuses.add(LoadingStatus.SUCCESS);

            } catch (Exception ex) {
                log.error("Loading failed for order {}: {}", eventBody.shippingOrderId(), ex.getMessage());
                loadingStatuses.add(LoadingStatus.FAILED);
            }
        }
        boolean anyFailed = loadingStatuses.stream()
                .anyMatch(status -> status == LoadingStatus.FAILED);

        LoadingCompletedEvent loadingCompletedEvent = new LoadingCompletedEvent(
                eventBody.shippingOrderId(),
                totalAmountLoaded,
                anyFailed ? LoadingStatus.FAILED : LoadingStatus.SUCCESS,
                Instant.now()
        );

        log.info("Loading completed for order {} with status: {}", eventBody.shippingOrderId(), loadingCompletedEvent);

        publishLoadingResult.publishLoadingResultEvent(loadingCompletedEvent);
    }
}
