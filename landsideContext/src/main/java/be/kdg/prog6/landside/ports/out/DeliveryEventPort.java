package be.kdg.prog6.landside.ports.out;

import be.kdg.prog6.landside.events.eventEntity.DeliveryEvent;

public interface DeliveryEventPort {

    void publishDelivery(DeliveryEvent deliveryEvent);
}
