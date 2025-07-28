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

    @Column(name = "isCompleted")
    private boolean isCompleted;

    public TruckJPAEntity(String licensePlate, float grossWeight, float netWeight, boolean isCompleted) {
        this.licensePlate = licensePlate;
        this.grossWeight = grossWeight;
        this.netWeight = netWeight;
        this.isCompleted = isCompleted;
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

    public boolean isCompleted() {
        return isCompleted;
    }

    public void setCompleted(boolean completed) {
        isCompleted = completed;
    }

    public TruckJPAEntity(UUID id, String licensePlate, float grossWeight, float netWeight, boolean isCompleted){
        this.id = id;
        this.licensePlate = licensePlate;
        this.grossWeight = grossWeight;
        this.netWeight = netWeight;
        this.isCompleted = isCompleted;
    }
}
