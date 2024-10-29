package be.kdg.prog6.landside.ports.out;

import be.kdg.prog6.landside.adapters.out.messaging.eventEntity.DeliveryEvent;

public interface DeliveryEventPort {

    boolean publishDelivery(DeliveryEvent deliveryEvent);
}
