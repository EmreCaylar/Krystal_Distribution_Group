package be.kdg.prog6.landside.ports.out;

import be.kdg.prog6.landside.adapters.out.messaging.commands.DeliveryCommand;
import be.kdg.prog6.landside.adapters.out.messaging.eventEntity.DeliveryEvent;
import be.kdg.prog6.landside.adapters.out.messaging.eventEntity.WeighInEvent;

public interface DeliveryEventPort {

    DeliveryCommand publishDelivery(DeliveryEvent deliveryEvent);
}
