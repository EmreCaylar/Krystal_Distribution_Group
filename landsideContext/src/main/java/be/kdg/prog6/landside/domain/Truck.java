package be.kdg.prog6.landside.domain;

import java.util.UUID;

public class Truck {
    private UUID id = UUID.randomUUID();
    private String licensePlate;
    private float grossWeight;
    private float netWeight;

    public Truck(String licensePlate, float grossWeight, float netWeight) {
        this.licensePlate = licensePlate;
        this.grossWeight = grossWeight;
        this.netWeight = netWeight;
    }

    public Truck(String licensePlate) {
        this.licensePlate = licensePlate;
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

    public Truck(UUID id, String licensePlate, float grossWeight, float netWeight) {
        this.id = id;
        this.licensePlate = licensePlate;
        this.grossWeight = grossWeight;
        this.netWeight = netWeight;
    }

    @Override
    public String toString() {
        return "Truck{" +
                "id=" + id +
                ", licensePlate='" + licensePlate + '\'' +
                ", grossWeight=" + grossWeight +
                ", netWeight=" + netWeight +
                '}';
    }
}
