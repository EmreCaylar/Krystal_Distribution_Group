package be.kdg.prog6.landside.ports.out;

import be.kdg.prog6.landside.domain.DeliveryAppointment;
import be.kdg.prog6.landside.domain.Truck;

import java.time.LocalDateTime;
import java.util.List;

public interface AppointmentPort {
    void SaveAppointment(DeliveryAppointment deliveryAppointment);

    DeliveryAppointment getAppointment(Truck truck);

    List<DeliveryAppointment> getAppointmentsAtHour(LocalDateTime localDateTime);
}
