package be.kdg.prog6.warehousing.adapters.out.db.entity;

import be.kdg.prog6.warehousing.domain.WarehouseAction;
import jakarta.persistence.*;
import org.hibernate.annotations.JdbcTypeCode;

import java.sql.Types;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(catalog = "warehousing", name = "warehouseActivity")
public class WarehouseJPAActivity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @JdbcTypeCode(Types.VARCHAR)
    private UUID uuid;

    @Enumerated(EnumType.STRING)
    private WarehouseAction warehouseAction;

    private double amount ;

    @JdbcTypeCode(Types.VARCHAR)
    private UUID warehouse;

    private LocalDateTime pit;


    public void setUuid(UUID uuid) {
        this.uuid = uuid;
    }

    public void setWarehouseAction(WarehouseAction warehouseAction) {
        this.warehouseAction = warehouseAction;
    }

    public void setWarehouse(UUID warehouse) {
        this.warehouse = warehouse;
    }

    public void setPit(LocalDateTime pit) {
        this.pit = pit;
    }

    public UUID getUuid() {
        return uuid;
    }

    public WarehouseAction getWarehouseAction() {
        return warehouseAction;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public UUID getWarehouse() {
        return warehouse;
    }

    public LocalDateTime getPit() {
        return pit;
    }
}
