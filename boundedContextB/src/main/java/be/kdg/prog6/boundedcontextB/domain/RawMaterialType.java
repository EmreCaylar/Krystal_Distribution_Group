package be.kdg.prog6.boundedcontextB.domain;

import java.util.UUID;

public class RawMaterialType {
    String name;
    String description;
    float storagePricePerDay;

    public RawMaterialType(String name, String description, float storagePricePerDay) {
        this.name = name;
        this.description = description;
        this.storagePricePerDay = storagePricePerDay;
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

    public float getStoragePricePerDay() {
        return storagePricePerDay;
    }

    public void setStoragePricePerDay(float storagePricePerDay) {
        this.storagePricePerDay = storagePricePerDay;
    }
}
