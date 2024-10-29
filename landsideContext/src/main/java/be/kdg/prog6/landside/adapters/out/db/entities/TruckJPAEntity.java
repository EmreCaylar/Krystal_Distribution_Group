package be.kdg.prog6.landside.adapters.out.db.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.util.UUID;

@Entity
@Table(catalog="landside", name = "truck")
public class TruckJPAEntity {

    @Id
    @Column(name = "truckId", updatable = false, nullable = false)
    private UUID id;

    @Column(name = "licensePlate", updatable = false, nullable = false)
    private String licensePlate;

    private float grossWeight;
    private float netWeight;

    public TruckJPAEntity(String licensePlate, float grossWeight, float netWeight) {
        this.licensePlate = licensePlate;
        this.grossWeight = grossWeight;
        this.netWeight = netWeight;
    }

    public TruckJPAEntity() {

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

    public TruckJPAEntity(UUID id, String licensePlate, float grossWeight, float netWeight) {
        this.id = id;
        this.licensePlate = licensePlate;
        this.grossWeight = grossWeight;
        this.netWeight = netWeight;
    }
}
