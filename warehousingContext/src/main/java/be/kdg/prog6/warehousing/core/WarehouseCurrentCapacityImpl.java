package be.kdg.prog6.warehousing.core;

import be.kdg.prog6.common.events.AppointmentEvent;
import be.kdg.prog6.common.events.WarehouseEvent;
import be.kdg.prog6.warehousing.domain.Seller;
import be.kdg.prog6.warehousing.domain.Warehouse;
import be.kdg.prog6.warehousing.domain.WarehouseActivity;
import be.kdg.prog6.warehousing.ports.in.ReceiveShipmentUseCase;
import be.kdg.prog6.warehousing.ports.in.WarehouseCurrentCapacityUseCase;
import be.kdg.prog6.warehousing.ports.out.PublishWarehousePort;
import be.kdg.prog6.warehousing.ports.out.WarehouseLoadPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class WarehouseCurrentCapacityImpl implements WarehouseCurrentCapacityUseCase {
    private static final Logger log = LoggerFactory.getLogger(WarehouseCurrentCapacityImpl.class);
    private final WarehouseLoadPort warehouseLoadPort;
    private final PublishWarehousePort publishWarehousePort;
    private ReceiveShipmentUseCase receiveShipmentUseCase;

    public WarehouseCurrentCapacityImpl(WarehouseLoadPort warehouseLoadPort, PublishWarehousePort publishWarehousePort, ReceiveShipmentUseCase receiveShipmentUseCase) {
        this.warehouseLoadPort = warehouseLoadPort;
        this.publishWarehousePort = publishWarehousePort;
        this.receiveShipmentUseCase = receiveShipmentUseCase;
    }

    @Override
    public int getCurrentCapacity(Warehouse.WarehouseUUID warehouseUUID) {
        Optional<Warehouse> warehouse =warehouseLoadPort.LoadWarehouseOfId(warehouseUUID);
        return warehouse.map(Warehouse::getStock).orElse(0);
    }

    @Override
    public List<WarehouseActivity> getCapacityHistory(Warehouse.WarehouseUUID warehouseUUID) {
        Optional<Warehouse> warehouse = warehouseLoadPort.LoadWarehouseOfId(warehouseUUID);
        return warehouse.get().getActivityWindow().getActivities();
    }

    @Override
    public double getCurrentCapacityPercentage(Warehouse.WarehouseUUID warehouseUUID) {
        Optional<Warehouse> warehouse = warehouseLoadPort.LoadWarehouseOfId(warehouseUUID);
        int currentCap = warehouse.get().getStock();
        return (double) currentCap / warehouse.get().getCapacityInKT();
    }

    @Override
    public WarehouseEvent getCurrentCapacityPercentage(AppointmentEvent command) {
        Optional<Warehouse> warehouse = receiveShipmentUseCase.searchWarehouse(new Seller.SellerUUID(UUID.fromString(command.getSellerId())), command.getMaterial());

//        TODO: something wrong here with calculating the stock
        int currentCap = warehouse.get().getStock();
        double db = (double) currentCap / warehouse.get().getCapacityInKT();
        WarehouseEvent wE = new WarehouseEvent(command.getAppointmentId(), warehouse.get().getWarehouseId().uuid(), db <= 0.80);
        publishWarehousePort.publishWarehouseCapacity(wE);
        return wE;
    }
}
