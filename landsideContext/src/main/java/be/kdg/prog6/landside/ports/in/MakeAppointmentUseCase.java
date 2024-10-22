package be.kdg.prog6.landside.ports.in;

import be.kdg.prog6.landside.adapters.out.persistance.AppointmentDTO;
import be.kdg.prog6.landside.domain.DeliveryAppointment;
import be.kdg.prog6.landside.domain.Truck;
import org.springframework.http.ResponseEntity;

import java.time.LocalDateTime;
import java.util.UUID;

public interface MakeAppointmentUseCase {

 ResponseEntity<String> createAppointmentBetter(AppointmentDTO appointmentDTO);

 boolean amountOfAppointments(LocalDateTime dateTime);


}
