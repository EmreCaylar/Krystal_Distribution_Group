package be.kdg.prog6.landside.ports.in;

import be.kdg.prog6.landside.domain.DeliveryAppointment;
import be.kdg.prog6.landside.domain.Truck;
import org.springframework.http.ResponseEntity;

import java.time.LocalDateTime;

public interface GateUseCase {
    boolean isAllowedToEnter(String licensePlate, LocalDateTime dateTime);
    DeliveryAppointment truckArrival(String licensePlate, LocalDateTime dateTime);
}
