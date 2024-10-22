package be.kdg.prog6.landside.ports.in;

import be.kdg.prog6.landside.domain.DeliveryAppointment;
import be.kdg.prog6.landside.domain.Truck;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public interface MakeAppointmentUseCase {
 DeliveryAppointment createAppointment(LocalDateTime dateTime, Truck truck, int amount, String material, UUID uuid);

 boolean amountOfAppointments(LocalDateTime dateTime);


}
