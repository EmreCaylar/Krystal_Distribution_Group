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
import java.util.*;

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
    public void unloadMaterialsIntoShip(SaleCommand command) {
        Seller.SellerUUID sellerUUID = new Seller.SellerUUID(command.sellerId());

        double totalAmountLoaded = 0;
        List<LoadingStatus> loadingStatuses = new ArrayList<>();

        for (SaleCommand.MaterialLine line : command.materialLines()) {
            try {
                Warehouse warehouse = findWarehouseWithHighestStock(sellerUUID, line.material());
                WarehouseActivity activity = warehouse.sellStock(line.amountInTons());

                // Persist warehouse activity through ports
                warehouseActivityCreatePort.forEach(port ->
                        port.createWarehouseActivity(warehouse.getWarehouseId(), activity));

                totalAmountLoaded += line.amountInTons();
                loadingStatuses.add(LoadingStatus.SUCCESS);

                log.info("Loaded {} tons from warehouse {}", line.amountInTons(), warehouse.getWarehouseId());
            } catch (Exception ex) {
                log.error("Failed to load {} tons for order {}: {}", line.amountInTons(),
                        command.shippingOrderId(), ex.getMessage());
                loadingStatuses.add(LoadingStatus.FAILED);
            }
        }

        LoadingStatus overallStatus = loadingStatuses.contains(LoadingStatus.FAILED)
                ? LoadingStatus.FAILED
                : LoadingStatus.SUCCESS;

        LoadingCompletedEvent completedEvent = new LoadingCompletedEvent(
                command.shippingOrderId(),
                totalAmountLoaded,
                overallStatus,
                Instant.now()
        );

        log.info("Loading completed for order {} with status {}", command.shippingOrderId(), overallStatus);
        publishLoadingResult.publishLoadingResultEvent(completedEvent);
    }

    private Warehouse findWarehouseWithHighestStock(Seller.SellerUUID sellerUUID, String material) {
        List<Warehouse> warehouses = warehouseLoadPort.LoadWarehouseOfIdWithMaterial(sellerUUID, material);

        return warehouses.stream()
                .max(Comparator.comparingDouble(Warehouse::getCurrentStock))
                .orElseThrow(() -> new NoWarehouseExistsException(
                        "No warehouse found for seller " + sellerUUID + " with material " + material));
    }


}
