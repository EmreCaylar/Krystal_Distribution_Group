package be.kdg.prog6.waterside.adapters.out.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "purchase_order", catalog = "waterside")
public class PurchaseOrderJPAEntity {

    @Id
    @Column(name = "id", nullable = false, updatable = false)
    private UUID id;

    @Column(name = "buyer", nullable = false)
    private UUID buyerEnterpriseNumber;

    @OneToMany(mappedBy = "purchaseOrder", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    private List<MaterialLineJPAEntity> materials;

    private LocalDateTime pickUpDateTime;

    private UUID sellerId;


    public PurchaseOrderJPAEntity() {}

    public PurchaseOrderJPAEntity(UUID id, UUID buyerEnterpriseNumber, List<MaterialLineJPAEntity> materials) {
        this.id = id;
        this.buyerEnterpriseNumber = buyerEnterpriseNumber;
        this.materials = materials;
    }
    public PurchaseOrderJPAEntity(UUID id, UUID buyerEnterpriseNumber, List<MaterialLineJPAEntity> materials, LocalDateTime pickUpDateTime, UUID sellerId) {
        this.id = id;
        this.buyerEnterpriseNumber = buyerEnterpriseNumber;
        this.materials = materials;
        this.pickUpDateTime = pickUpDateTime;
        this.sellerId = sellerId;
    }

    public UUID getSellerId() {
        return sellerId;
    }

    public void setSellerId(UUID sellerId) {
        this.sellerId = sellerId;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public void setBuyerEnterpriseNumber(UUID buyerEnterpriseNumber) {
        this.buyerEnterpriseNumber = buyerEnterpriseNumber;
    }

    public void setMaterials(List<MaterialLineJPAEntity> materials) {
        this.materials = materials;
    }

    public LocalDateTime getPickUpDateTime() {
        return pickUpDateTime;
    }

    public void setPickUpDateTime(LocalDateTime pickUpDateTime) {
        this.pickUpDateTime = pickUpDateTime;
    }

    public UUID getId() {
        return id;
    }

    public UUID getBuyerEnterpriseNumber() {
        return buyerEnterpriseNumber;
    }

    public List<MaterialLineJPAEntity> getMaterials() {
        return materials;
    }
}
