package be.kdg.prog6.landside.ports.out;

import be.kdg.prog6.landside.adapters.out.messaging.DeliverEvent;
import be.kdg.prog6.landside.adapters.out.messaging.WarehouseCommand;

public interface PublishingEvent {
    WarehouseCommand publish(DeliverEvent deliveryDto);
}
