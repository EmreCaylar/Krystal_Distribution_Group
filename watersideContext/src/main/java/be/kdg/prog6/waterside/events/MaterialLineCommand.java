package be.kdg.prog6.waterside.events;

public class MaterialLineCommand {
    private String material;
    private int amountInTons;
    private float pricePerTonn;

    public MaterialLineCommand(String material, int amountInTons, float pricePerTonn) {
        this.material = material;
        this.amountInTons = amountInTons;
        this.pricePerTonn = pricePerTonn;
    }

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

