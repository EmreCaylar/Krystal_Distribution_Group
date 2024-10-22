package be.kdg.prog6.landside.core;

import be.kdg.prog6.landside.domain.Truck;
import be.kdg.prog6.landside.ports.in.MakeTruckUseCase;
import be.kdg.prog6.landside.ports.out.SaveLoadedTruck;
import org.springframework.stereotype.Service;

@Service
public class CreateLoadedTruckImpl implements MakeTruckUseCase {
    private final SaveLoadedTruck saveLoadedTruck;

    public CreateLoadedTruckImpl(SaveLoadedTruck saveLoadedTruck) {
        this.saveLoadedTruck = saveLoadedTruck;
    }

    @Override
    public Truck createTruck(String licensePlate) {
        Truck truck = new Truck(licensePlate, 0.0f, 0.0f);
        saveLoadedTruck.SaveTruck(truck);
        return truck;
    }
}
