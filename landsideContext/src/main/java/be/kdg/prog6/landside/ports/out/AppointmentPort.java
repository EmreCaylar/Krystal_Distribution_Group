package be.kdg.prog6.landside.ports.out;

import be.kdg.prog6.landside.domain.DeliveryAppointment;
import be.kdg.prog6.landside.domain.Truck;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public interface AppointmentPort {

    DeliveryAppointment getAppointment(Truck truck);
    DeliveryAppointment getAppointmentById(UUID appointmentId);
    List<DeliveryAppointment> fetchAppointmentOnDate(LocalDate date);
    List<DeliveryAppointment> fetchAppointmentsInProgress(LocalDate date);

}
