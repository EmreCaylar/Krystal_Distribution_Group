package be.kdg.prog6.landside.ports.out;

import be.kdg.prog6.landside.adapters.out.db.entities.TruckJPAEntity;
import be.kdg.prog6.landside.domain.Truck;

import java.util.UUID;

public interface TruckPort {
    Truck getTruck(String licensePlate);
    Truck findByLicensePlateAndInProgress(String licensePlate);
    Truck getTruckById(UUID truckId);

}
