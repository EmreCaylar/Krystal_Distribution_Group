package be.kdg.prog6.landside.domain;

public class Truck {
    String licensePlate;
    float grossWeight;
    float netWeight;

    public Truck(String licensePlate, float grossWeight, float netWeight) {
        this.licensePlate = licensePlate;
        this.grossWeight = grossWeight;
        this.netWeight = netWeight;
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
}
