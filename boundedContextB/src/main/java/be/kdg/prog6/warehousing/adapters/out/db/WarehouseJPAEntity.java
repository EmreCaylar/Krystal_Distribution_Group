package be.kdg.prog6.warehousing.adapters.out.db;

import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(catalog = "warehousing", name = "warehouse")
public class WarehouseJPAEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "warehouse", updatable = false, nullable = false)
    private UUID warehouseUUID = UUID.randomUUID();


    private String name;


    public WarehouseJPAEntity(String name) {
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

    @Override
    public String toString() {
        return "WarehouseJPAEntity{" +
                "warehouseUUID=" + warehouseUUID +
                ", name='" + name + '\'' +
                '}';
    }

    public static void main(String[] args) {
        System.out.println(new WarehouseJPAEntity("warehouse 2"));
    }
}
