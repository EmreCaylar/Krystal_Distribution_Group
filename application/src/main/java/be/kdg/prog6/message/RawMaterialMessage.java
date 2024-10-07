package be.kdg.prog6.message;

// In a shared package accessible by both contexts
public class RawMaterialMessage {
    private String type; // Use String or Enum to identify type
    private float quantity;

    // Constructors, Getters, and Setters
    public RawMaterialMessage() {}

    public RawMaterialMessage(String type, float quantity) {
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

