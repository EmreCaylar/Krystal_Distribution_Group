package be.kdg.prog6.landside.ports.out;

import be.kdg.prog6.landside.events.eventEntity.AppointmentInformationCommand;

public interface PublishingEvent {
    void warehouseStorageQuery(AppointmentInformationCommand deliveryDto);

}
