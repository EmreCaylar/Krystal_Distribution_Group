package be.kdg.prog6.landside.ports.in;

import be.kdg.prog6.landside.domain.DeliveryAppointment;
import be.kdg.prog6.landside.domain.Truck;

import java.time.LocalDateTime;

public interface MakeTruckUseCase {
    Truck createTruck(String licensePlate);

}
