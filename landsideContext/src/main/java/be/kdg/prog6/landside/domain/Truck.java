package be.kdg.prog6.landside.domain;

import java.util.UUID;

public class Truck {
    private UUID id = UUID.randomUUID();
    private String licensePlate;
    private float grossWeight;
    private float netWeight;
    private boolean isCompleted;

    public Truck(String licensePlate, float grossWeight, float netWeight, boolean isCompleted) {
        this.licensePlate = licensePlate;
        this.grossWeight = grossWeight;
        this.netWeight = netWeight;
        this.isCompleted = isCompleted;
    }

    public Truck(String licensePlate) {
        this.licensePlate = licensePlate;
        isCompleted = false;
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public void setLicensePlate(String licensePlate) {
        this.licensePlate = licensePlate;
    }

    public float getGrossWeight() {
        return grossWeight;
    }

    public void setGrossWeight(float grossWeight) {
        this.grossWeight = grossWeight;
    }

    public float getNetWeight() {
        return netWeight;
    }

    public void setNetWeight(float netWeight) {
        this.netWeight = netWeight;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public boolean isCompleted() {
        return isCompleted;
    }

    public void setCompleted(boolean completed) {
        isCompleted = completed;
    }

    public Truck(UUID id, String licensePlate, float grossWeight, float netWeight, boolean isCompleted) {
        this.id = id;
        this.licensePlate = licensePlate;
        this.grossWeight = grossWeight;
        this.netWeight = netWeight;
        this.isCompleted = isCompleted;
    }

    @Override
    public String toString() {
        return "Truck{" +
                "id=" + id +
                ", licensePlate='" + licensePlate + '\'' +
                ", grossWeight=" + grossWeight +
                ", netWeight=" + netWeight +
                ", isCompleted=" + isCompleted +
                '}';
    }

    public void setCompleted() {
        this.isCompleted = true;
    }
}
