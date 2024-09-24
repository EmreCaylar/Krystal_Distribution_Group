package be.kdg.prog6.landside.ports.out;

import be.kdg.prog6.landside.domain.DeliveryAppointment;

public interface SaveMadeAppointment {
    void SaveAppointment(DeliveryAppointment deliveryAppointment);
}
