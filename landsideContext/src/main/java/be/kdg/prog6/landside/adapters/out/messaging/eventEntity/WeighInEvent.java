package be.kdg.prog6.landside.adapters.out.messaging.eventEntity;

import java.util.UUID;

public class WeighInEvent {
    UUID appointmentId;
    String licenseplate;
    String sellerId;
    String material;

    public WeighInEvent(UUID appointmentId, String licenseplate, String sellerId, String material) {
        this.appointmentId = appointmentId;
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
        return "WeighInEvent{" +
                "licenseplate='" + licenseplate + '\'' +
                ", sellerId='" + sellerId + '\'' +
                ", material='" + material + '\'' +
                '}';
    }
}
