package be.kdg.prog6.landside.ports.in;

import be.kdg.prog6.landside.adapters.out.persistance.AppointmentDTO;
import org.springframework.http.ResponseEntity;

import java.time.LocalDateTime;

public interface MakeAppointmentUseCase {

 ResponseEntity<String> createAppointment(AppointmentDTO appointmentDTO);

 boolean amountOfAppointments(LocalDateTime dateTime);



}
