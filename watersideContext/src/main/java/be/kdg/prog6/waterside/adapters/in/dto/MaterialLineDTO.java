package be.kdg.prog6.waterside.adapters.in.dto;

public class MaterialLineDTO {
    private String material;
    private int amountInTons;
    private float pricePerTonn;

    // Getters and setters
    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    public int getAmountInTons() {
        return amountInTons;
    }

    public void setAmountInTons(int amountInTons) {
        this.amountInTons = amountInTons;
    }

    public float getPricePerTonn() {
        return pricePerTonn;
    }

    public void setPricePerTonn(float pricePerTonn) {
        this.pricePerTonn = pricePerTonn;
    }
}
