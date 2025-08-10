package be.kdg.prog6.warehousing.adapters.out.db.entity;

import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(catalog = "warehousing", name = "seller")
public class SellerJPAEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "sellerUUID", updatable = false, nullable = false)
    private UUID sellerId;

    private String companyName;

    public SellerJPAEntity() {

    }

    @Override
    public String toString() {
        return "SellerJPAEntity{" +
                "sellerId=" + sellerId +
                ", companyName='" + companyName + '\'' +
                '}';
    }

    public SellerJPAEntity(UUID sellerId, String companyName) {
        this.sellerId = sellerId;
        this.companyName = companyName;
    }

    public UUID getSellerId() {
        return sellerId;
    }

    public void setSellerId(UUID sellerId) {
        this.sellerId = sellerId;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }
}
