package be.kdg.prog6.common.persistance;

public class WarehouseCapacityCheckRequest {

    private String sellerId;
    private String material;

    public WarehouseCapacityCheckRequest() {
    }

    public WarehouseCapacityCheckRequest(String sellerId, String material) {
        this.sellerId = sellerId;
        this.material = material;
    }

    public String getSellerId() {
        return sellerId;
    }

    public void setSellerId(String sellerId) {
        this.sellerId = sellerId;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }
}
