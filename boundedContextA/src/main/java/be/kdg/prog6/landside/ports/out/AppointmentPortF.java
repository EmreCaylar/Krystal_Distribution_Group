package be.kdg.prog6.landside.ports.out;

import be.kdg.prog6.landside.domain.DeliveryAppointment;
import be.kdg.prog6.landside.domain.Truck;

public interface AppointmentPortF {
    void SaveAppointment(DeliveryAppointment deliveryAppointment);

    DeliveryAppointment getAppointment(Truck truck);

//    List<DeliveryAppointment> getAppointmentsAtHour(LocalDateTime localDateTime);
}
