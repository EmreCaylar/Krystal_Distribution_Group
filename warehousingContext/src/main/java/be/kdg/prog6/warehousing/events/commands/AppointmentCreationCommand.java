package be.kdg.prog6.warehousing.events.commands;

import be.kdg.prog6.warehousing.events.Event;

import java.util.UUID;

public class AppointmentCreationCommand implements Event {
    UUID appointmentId;
    String licenseplate;
    String sellerId;
    String material;

    public AppointmentCreationCommand(String licenseplate, String sellerId, String material) {
        this.licenseplate = licenseplate;
        this.sellerId = sellerId;
        this.material = material;
    }

    public UUID getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(UUID appointmentId) {
        this.appointmentId = appointmentId;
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
        return "AppointmentCreationCommand{" +
                "licenseplate='" + licenseplate + '\'' +
                ", sellerId='" + sellerId + '\'' +
                ", material='" + material + '\'' +
                '}';
    }

    // Static method to parse the DeliverEvent string
    public static AppointmentCreationCommand fromString(String deliverEventString) {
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

        // Return a new instance of AppointmentCreationCommand
        return new AppointmentCreationCommand(licenseplate, sellerId, material);
    }
}
