package be.kdg.prog6.landside.adapters.out.messaging.eventEntity;

public class WeighInEvent {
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
}
