package be.kdg.prog6.landside.ports.in;

public interface WeighingBridgeUseCase {
    boolean weightIn(String licenseplate, float weight);
    void weighOut();
}
