package be.kdg.prog6.waterside.adapters.in.dto;

import be.kdg.prog6.waterside.domain.MaterialLine;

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

    public MaterialLineDTO(String material, int amountInTons, float pricePerTonn) {
        this.material = material;
        this.amountInTons = amountInTons;
        this.pricePerTonn = pricePerTonn;
    }

    @Override
    public String toString() {
        return "MaterialLineDTO{" +
                "material='" + material + '\'' +
                ", amountInTons=" + amountInTons +
                ", pricePerTonn=" + pricePerTonn +
                '}';
    }
    public static MaterialLineDTO fromDomain(MaterialLine line) {
        return new MaterialLineDTO(
                line.material(),
                line.amountInTons(),
                line.pricePerTonn()
        );
    }
}
