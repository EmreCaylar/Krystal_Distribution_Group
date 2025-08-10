package be.kdg.prog6.warehousing.adapters.out.db.entity;

import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(catalog = "warehousing", name = "warehouse")
public class WarehouseJPAEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "warehouseUUID", updatable = false, nullable = false)
    private UUID warehouseUUID = UUID.randomUUID();


    private int capacityInKT;
    private int currentStock;

    @ManyToOne
    @JoinColumn(name = "sellerUUID", nullable = false)
    private SellerJPAEntity ownedBy;


    @ManyToOne
    @JoinColumn(name = "rawMaterial", nullable = false)
    private RawMaterialJPAEntity material;


    public WarehouseJPAEntity() {

    }

    public WarehouseJPAEntity(UUID warehouseUUID, int capacityInKT, int currentStock) {
        this.warehouseUUID = warehouseUUID;
        this.capacityInKT = capacityInKT;
        this.currentStock = currentStock;
    }

    public UUID getWarehouseUUID() {
        return warehouseUUID;
    }

    public void setWarehouseUUID(UUID warehouseUUID) {
        this.warehouseUUID = warehouseUUID;
    }

    public int getCapacityInKT() {
        return capacityInKT;
    }

    public void setCapacityInKT(int capacityInKT) {
        this.capacityInKT = capacityInKT;
    }

    public int getCurrentStock() {
        return currentStock;
    }

    public void setCurrentStock(int currentStock) {
        this.currentStock = currentStock;
    }

    public SellerJPAEntity getOwnedBy() {
        return ownedBy;
    }

    public void setOwnedBy(SellerJPAEntity ownedBy) {
        this.ownedBy = ownedBy;
    }

    public RawMaterialJPAEntity getMaterial() {
        return material;
    }

    public void setMaterial(RawMaterialJPAEntity material) {
        this.material = material;
    }
}
