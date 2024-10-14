package be.kdg.prog6.warehousing.adapters.out.persistance;

// In Landside context

import java.util.UUID;

public class RawMaterialDTO {
    private UUID id;
    private String name;
    private String description;
    private int storagePricePerDay;
    private int pricePerTon;

    public RawMaterialDTO(UUID id, String name, String description, int storagePricePerDay, int pricePerTon) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.storagePricePerDay = storagePricePerDay;
        this.pricePerTon = pricePerTon;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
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
}

