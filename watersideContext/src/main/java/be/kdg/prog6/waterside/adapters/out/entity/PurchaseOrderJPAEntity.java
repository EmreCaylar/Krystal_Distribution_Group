package be.kdg.prog6.waterside.adapters.out.entity;

import jakarta.persistence.*;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "purchase_order", catalog = "waterside")
public class PurchaseOrderJPAEntity {

    @Id
    @Column(name = "id", nullable = false, updatable = false)
    private UUID id;

    @Column(name = "buyer", nullable = false)
    private UUID buyerEnterpriseNumber; // Flattened EnterpriseNumber (e.g. as String)

    @OneToMany(mappedBy = "purchaseOrder", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    private List<MaterialLineJPAEntity> materials;

    public PurchaseOrderJPAEntity() {}

    public PurchaseOrderJPAEntity(UUID id, UUID buyerEnterpriseNumber, List<MaterialLineJPAEntity> materials) {
        this.id = id;
        this.buyerEnterpriseNumber = buyerEnterpriseNumber;
        this.materials = materials;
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
