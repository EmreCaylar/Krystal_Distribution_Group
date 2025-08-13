package be.kdg.prog6.warehousing.events.events;

import be.kdg.prog6.warehousing.domain.WarehouseActivity;

import java.util.List;

public class WarehouseData {
    private int pricePerTon;
    private String material;
    private List<WarehouseActivity> activities;

    @Override
    public String toString() {
        return "WarehouseData{" +
                "someIntField=" + pricePerTon +
                ", material='" + material + '\'' +
                ", activities=" + activities +
                '}';
    }

    public WarehouseData(int someIntField, String material, List<WarehouseActivity> activities) {
        this.pricePerTon = someIntField;
        this.material = material;
        this.activities = activities;
    }

    public int getPricePerTon() {
        return pricePerTon;
    }

    public void setPricePerTon(int pricePerTon) {
        this.pricePerTon = pricePerTon;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    public List<WarehouseActivity> getActivities() {
        return activities;
    }

    public void setActivities(List<WarehouseActivity> activities) {
        this.activities = activities;
    }
}
