package be.kdg.prog6.invoicing.adapters.out.db.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(catalog = "invoicing", name = "line_items")
public class LineItemJpaEntity {

    @Id
    @GeneratedValue
    private UUID uuid;

    @Column(name = "material_name", nullable = false)
    private String materialName;

    @Column(name = "amount_in_tons", nullable = false)
    private double amountInTons;

    @Column(name = "date_of_arrival", nullable = false)
    private LocalDateTime dateOfArrival;

    @Column(name = "days_of_storage", nullable = false)
    private int daysOfStorage;

    @Column(name = "charge", precision = 19, scale = 2)
    private BigDecimal charge;

    private LocalDate endDate;
    private boolean activeForStorage;


    protected LineItemJpaEntity() {
        // Required by JPA
    }

    public LineItemJpaEntity(UUID uuid, String materialName, double amountInTons, LocalDateTime dateOfArrival, int daysOfStorage, BigDecimal charge, boolean activeForStorage, LocalDate endDate) {
        this.uuid = uuid;
        this.materialName = materialName;
        this.amountInTons = amountInTons;
        this.dateOfArrival = dateOfArrival;
        this.daysOfStorage = daysOfStorage;
        this.charge = charge;
        this.activeForStorage = activeForStorage;
        this.endDate = endDate;
    }

    public boolean isActiveForStorage() {
        return activeForStorage;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public void setActiveForStorage(boolean activeForStorage) {
        this.activeForStorage = activeForStorage;
    }

    public void setMaterialName(String materialName) {
        this.materialName = materialName;
    }

    public void setAmountInTons(double amountInTons) {
        this.amountInTons = amountInTons;
    }

    public void setDateOfArrival(LocalDateTime dateOfArrival) {
        this.dateOfArrival = dateOfArrival;
    }

    public LineItemJpaEntity(String materialName, double amountInTons, LocalDateTime dateOfArrival) {
        this.uuid = UUID.randomUUID();
        this.materialName = materialName;
        this.amountInTons = amountInTons;
        this.dateOfArrival = dateOfArrival;
        this.daysOfStorage = 0;
        this.charge = BigDecimal.ZERO;
    }

    public UUID getUuid() {
        return uuid;
    }

    public void setUuid(UUID uuid) {
        this.uuid = uuid;
    }

    public String getMaterialName() {
        return materialName;
    }

    public double getAmountInTons() {
        return amountInTons;
    }

    public LocalDateTime getDateOfArrival() {
        return dateOfArrival;
    }

    public int getDaysOfStorage() {
        return daysOfStorage;
    }

    public void setDaysOfStorage(int daysOfStorage) {
        this.daysOfStorage = daysOfStorage;
    }

    public BigDecimal getCharge() {
        return charge;
    }

    public void setCharge(BigDecimal charge) {
        this.charge = charge;
    }
}
