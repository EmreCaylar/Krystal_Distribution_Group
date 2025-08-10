package be.kdg.prog6.warehousing.adapters.out.db.entity;


import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(catalog = "warehousing", name = "rawMaterial")
public class RawMaterialJPAEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "rawMaterial", updatable = false, nullable = false)
    private UUID rawMaterialUUID = UUID.randomUUID();

    private String name;

    @Column(length = 2000)
    private String description;

    private int storagePricePerDay;

    private int pricePerTon;

    public RawMaterialJPAEntity() {
    }

    public RawMaterialJPAEntity(UUID rawMaterialUUID, String name, String description, int storagePricePerDay, int pricePerTon) {
        this.rawMaterialUUID = rawMaterialUUID;
        this.name = name;
        this.description = description;
        this.storagePricePerDay = storagePricePerDay;
        this.pricePerTon = pricePerTon;
    }

    public UUID getRawMaterialUUID() {
        return rawMaterialUUID;
    }

    public void setRawMaterialUUID(UUID rawMaterialUUID) {
        this.rawMaterialUUID = rawMaterialUUID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getStoragePricePerDay() {
        return storagePricePerDay;
    }

    public void setStoragePricePerDay(int storagePricePerDay) {
        this.storagePricePerDay = storagePricePerDay;
    }

    public int getPricePerTon() {
        return pricePerTon;
    }

    public void setPricePerTon(int pricePerTon) {
        this.pricePerTon = pricePerTon;
    }

    @Override
    public String toString() {
        return "RawMaterialJPAEntity{" +
                "rawMaterialUUID=" + rawMaterialUUID +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", storagePricePerDay=" + storagePricePerDay +
                ", pricePerTon=" + pricePerTon +
                '}';
    }
}
