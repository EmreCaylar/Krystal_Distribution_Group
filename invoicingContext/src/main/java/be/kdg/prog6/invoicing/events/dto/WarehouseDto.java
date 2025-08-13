package be.kdg.prog6.invoicing.events.dto;

import java.util.List;

public class WarehouseDto {
    private int pricePerTon;
    private String material;
    private List<WarehouseActivityDto> activities;

    @Override
    public String toString() {
        return "WarehouseDto{" +
                "pricePerTon=" + pricePerTon +
                ", material='" + material + '\'' +
                ", activities=" + activities +
                '}';
    }

    public WarehouseDto() {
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

    public List<WarehouseActivityDto> getActivities() {
        return activities;
    }

    public void setActivities(List<WarehouseActivityDto> activities) {
        this.activities = activities;
    }

    public WarehouseDto(int pricePerTon, String material, List<WarehouseActivityDto> activities) {
        this.pricePerTon = pricePerTon;
        this.material = material;
        this.activities = activities;
    }
}
