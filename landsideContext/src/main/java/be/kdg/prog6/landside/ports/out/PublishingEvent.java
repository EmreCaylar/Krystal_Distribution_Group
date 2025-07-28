package be.kdg.prog6.landside.ports.out;

import be.kdg.prog6.common.events.AppointmentEvent;

public interface PublishingEvent {
    void warehouseStorageQuery(AppointmentEvent deliveryDto);

}
