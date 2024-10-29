package be.kdg.prog6.landside.ports.in;

import java.util.UUID;

public interface WeighingBridgeUseCase {
    boolean weightIn(String licenseplate, float weight);
    boolean weighOut(String licensePlate, float weight);
    UUID getWarehouse(String licensePlate);
}
