package be.kdg.prog6.warehousing.ports.in;

import be.kdg.prog6.warehousing.events.events.WarehouseEvent;
import be.kdg.prog6.warehousing.events.commands.AppointmentCreationCommand;
import be.kdg.prog6.warehousing.domain.Warehouse;
import be.kdg.prog6.warehousing.domain.WarehouseActivity;

import java.util.List;

public interface WarehouseCurrentCapacityUseCase {
    int getCurrentCapacity(Warehouse.WarehouseUUID warehouseUUID);

    List<WarehouseActivity> getCapacityHistory(Warehouse.WarehouseUUID warehouseUUID);

    double getCurrentCapacityPercentage(Warehouse.WarehouseUUID warehouseUUID);
    WarehouseEvent getCurrentCapacityPercentage(AppointmentCreationCommand command);
}
