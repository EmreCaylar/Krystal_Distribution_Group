package be.kdg.prog6.warehousing.adapters.in.messaging.commands;

import java.util.UUID;

public class WeighInEvent {
    UUID appointmentId;
    String licenseplate;
    String sellerId;
    String material;

    public WeighInEvent(String licenseplate, String sellerId, String material) {
        this.licenseplate = licenseplate;
        this.sellerId = sellerId;
        this.material = material;
    }

    public String getLicenseplate() {
        return licenseplate;
    }

    public void setLicenseplate(String licenseplate) {
        this.licenseplate = licenseplate;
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

    @Override
    public String toString() {
        return "WeighInEvent{" +
                "licenseplate='" + licenseplate + '\'' +
                ", sellerId='" + sellerId + '\'' +
                ", material='" + material + '\'' +
                '}';
    }

    // Static method to parse the DeliverEvent string
    public static WeighInEvent fromString(String deliverEventString) {
        // Remove the prefix and braces
        deliverEventString = deliverEventString.replace("DeliverEvent{", "").replace("}", "");

        // Split the string by commas
        String[] parts = deliverEventString.split(", ");

        String licenseplate = "";
        String sellerId = "";
        String material = "";

        // Iterate through each part and extract key-value pairs
        for (String part : parts) {
            String[] keyValue = part.split("=");
            String key = keyValue[0].trim();
            String value = keyValue[1].replace("'", "").trim(); // Remove single quotes

            switch (key) {
                case "licenseplate":
                    licenseplate = value;
                    break;
                case "sellerId":
                    sellerId = value;
                    break;
                case "material":
                    material = value;
                    break;
            }
        }

        // Return a new instance of WeighInEvent
        return new WeighInEvent(licenseplate, sellerId, material);
    }
}
