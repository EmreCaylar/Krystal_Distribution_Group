package be.kdg.prog6.landside.ports.out;

import be.kdg.prog6.landside.adapters.out.messaging.eventEntity.WeighInEvent;
import be.kdg.prog6.landside.adapters.out.messaging.commands.DeliveryCommand;
import be.kdg.prog6.landside.adapters.out.messaging.commands.WarehouseCommand;

public interface PublishingEvent {
    WarehouseCommand publishWeighIn(WeighInEvent deliveryDto);

}
