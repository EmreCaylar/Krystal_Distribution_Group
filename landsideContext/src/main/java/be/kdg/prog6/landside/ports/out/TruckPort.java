package be.kdg.prog6.landside.ports.out;

import be.kdg.prog6.landside.domain.Truck;

public interface TruckPort {
    Truck getTruck(String licensePlate);

}
