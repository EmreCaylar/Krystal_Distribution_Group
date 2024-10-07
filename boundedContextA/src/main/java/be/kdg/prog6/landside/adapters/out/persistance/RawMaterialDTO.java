package be.kdg.prog6.landside.adapters.out.persistance;

// In Landside context

public class RawMaterialDTO {
    private String type;
    private float quantity;

    // Constructors, Getters, and Setters
    public RawMaterialDTO(String type, float quantity) {
        this.type = type;
        this.quantity = quantity;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public float getQuantity() {
        return quantity;
    }

    public void setQuantity(float quantity) {
        this.quantity = quantity;
    }
}

