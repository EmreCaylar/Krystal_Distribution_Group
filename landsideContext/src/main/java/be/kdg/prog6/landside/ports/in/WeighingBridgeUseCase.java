package be.kdg.prog6.landside.ports.in;

import be.kdg.prog6.landside.domain.Warehouse;

import java.util.Optional;
import java.util.UUID;

public interface WeighingBridgeUseCase {
    boolean weightIn(String licenseplate, float weight);
    void weighOut();
    UUID getWarehouse(String licensePlate);
}
