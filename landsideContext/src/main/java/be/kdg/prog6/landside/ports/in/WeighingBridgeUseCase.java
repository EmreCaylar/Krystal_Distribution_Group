package be.kdg.prog6.landside.ports.in;

import java.util.UUID;

public interface WeighingBridgeUseCase {
    boolean weightIn(String licenseplate, float weight);
    boolean weighOut(UUID pdt, String licensePlate, float weight);
    UUID getWarehouse(String licensePlate);
}
