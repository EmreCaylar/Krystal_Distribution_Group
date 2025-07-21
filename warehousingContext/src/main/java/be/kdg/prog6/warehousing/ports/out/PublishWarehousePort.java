package be.kdg.prog6.warehousing.ports.out;

import be.kdg.prog6.common.events.WarehouseEvent;

public interface PublishWarehousePort {
    void publishWarehouseCapacity(WarehouseEvent warehouseEvent);
}
