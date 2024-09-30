package be.kdg.prog6.boundedcontextB.adapters.out.db;

import jakarta.persistence.*;
import org.hibernate.annotations.GenericGenerator;

import java.util.UUID;

@Entity
@Table(catalog = "warehousing", name = "warehouse")
public class WarehouseJPAEntity {

    @Id
    @GeneratedValue(generator = "UUID")
    @GenericGenerator(
            name = "UUID",
            strategy = "org.hibernate.id.UUIDGenerator"
    )
    @Column(name = "warehouse", updatable = false, nullable = false)
    private UUID warehouseUUID;

    private String name;


    public WarehouseJPAEntity(UUID warehouseUUID, String name) {
        this.warehouseUUID = warehouseUUID;
        this.name = name;
    }

    public WarehouseJPAEntity() {

    }

    public UUID getWarehouseUUID() {
        return warehouseUUID;
    }

    public void setWarehouseUUID(UUID warehouseUUID) {
        this.warehouseUUID = warehouseUUID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
