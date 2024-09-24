package be.kdg.prog6.landside.ports.in;

import be.kdg.prog6.landside.domain.DeliveryAppointment;

import java.time.LocalDate;
import java.time.LocalDateTime;

public interface MakeAppointmentUseCase {
 DeliveryAppointment createAppointment(LocalDateTime dateTime);
}
