package be.kdg.prog6.warehousing.core;

import be.kdg.prog6.warehousing.domain.Seller;
import be.kdg.prog6.warehousing.domain.Warehouse;
import be.kdg.prog6.warehousing.domain.WarehouseActivity;
import be.kdg.prog6.warehousing.events.commands.IncomingShipmentCommand;
import be.kdg.prog6.warehousing.ports.in.ReceiveShipmentUseCase;
import be.kdg.prog6.warehousing.ports.out.*;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class IncomingShipmentImpl implements ReceiveShipmentUseCase {
    private final RegisterShipment registerShipment;
    private final WarehouseLoadPort warehouseLoadPort;
    private final UpdateWarehouseStockPort updateWarehouseStockPort;
    private final List<WarehouseActivityCreatePort> warehouseActivityCreatePort;

    public IncomingShipmentImpl(RegisterShipment registerShipment, WarehouseLoadPort warehouseLoadPort, UpdateWarehouseStockPort updateWarehouseStockPort, List<WarehouseActivityCreatePort> warehouseActivityCreatePort) {
        this.registerShipment = registerShipment;
        this.warehouseLoadPort = warehouseLoadPort;
        this.updateWarehouseStockPort = updateWarehouseStockPort;
        this.warehouseActivityCreatePort = warehouseActivityCreatePort;
    }

    @Override
    @Transactional
    public void receiveShipment(IncomingShipmentCommand incomingShipmentCommand) {
//        registerShipment.saveShipment(incomingShipmentCommand);
        Warehouse warehouse;

        Optional<Warehouse> optionalWarehouse = warehouseLoadPort.LoadWarehouseOfId(incomingShipmentCommand.warehouse());
        if (optionalWarehouse.isEmpty()){
            throw new NullPointerException("Warehouse not found for ID: " + incomingShipmentCommand.warehouse());
        } else {
            warehouse = optionalWarehouse.get();
//            updateWarehouseStockPort.updateWarehouse(warehouse);
            WarehouseActivity warehouseActivity = warehouse.saveStock(incomingShipmentCommand.amount());
            warehouseActivityCreatePort.forEach(port -> port.createWarehouseActivity(warehouse.getWarehouseId(), warehouseActivity));
        }
    }

    @Override
    public Optional<Warehouse> searchWarehouse(Seller.SellerUUID sellerUUID, String materials) {
        return warehouseLoadPort.LoadWarehouseOfIdWithMaterial(sellerUUID, materials).stream().findFirst();
//                .stream().filter(warehouse -> warehouse.getRawMaterials().getName().equals(materials)).findFirst();

    }

}
