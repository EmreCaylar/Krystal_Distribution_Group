package be.kdg.prog6.warehousing.ports.out;

import be.kdg.prog6.warehousing.events.events.WarehouseEvent;

public interface PublishWarehousePort {
    void publishWarehouseCapacity(WarehouseEvent warehouseEvent);
}
