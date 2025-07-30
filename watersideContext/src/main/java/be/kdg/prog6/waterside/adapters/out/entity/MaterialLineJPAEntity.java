package be.kdg.prog6.waterside.adapters.out.entity;

import jakarta.persistence.*;
import java.util.UUID;
@Entity
@Table(name = "material_line", catalog = "waterside")
public class MaterialLineJPAEntity {

    @Id
    @GeneratedValue
    private UUID id;

    private String material;
    private int amount;

    @ManyToOne
    @JoinColumn(name = "purchase_order_id", nullable = false)
    private PurchaseOrderJPAEntity purchaseOrder;

    public MaterialLineJPAEntity() {}

    public MaterialLineJPAEntity(String material, int amount, PurchaseOrderJPAEntity purchaseOrder) {
        this.material = material;
        this.amount = amount;
        this.purchaseOrder = purchaseOrder;
    }

    public UUID getId() {
        return id;
    }

    public String getMaterial() {
        return material;
    }

    public int getAmount() {
        return amount;
    }

    public PurchaseOrderJPAEntity getPurchaseOrder() {
        return purchaseOrder;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public void setPurchaseOrder(PurchaseOrderJPAEntity purchaseOrder) {
        this.purchaseOrder = purchaseOrder;
    }
}
