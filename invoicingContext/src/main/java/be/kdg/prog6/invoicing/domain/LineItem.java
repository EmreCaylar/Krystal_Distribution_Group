package be.kdg.prog6.invoicing.domain;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.UUID;

public class LineItem {
    private UUID uuid;
    private final String materialName;
    private double amountInTons;
    private final LocalDateTime dateOfArrival;
    private int daysOfStorage;
    private BigDecimal charge;
    private boolean activeForStorage = true;
    private LocalDate endDate;

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public void setAmountInTons(double amountInTons) {
        this.amountInTons = amountInTons;
    }


    public LineItem(String materialName, double amountInTons, LocalDateTime dateOfArrival, int price) {
        this.materialName = materialName;
        this.amountInTons = amountInTons;
        this.dateOfArrival = dateOfArrival;
        this.daysOfStorage = ((int) ChronoUnit.MINUTES.between(dateOfArrival, LocalDateTime.now()) +1439)/1440;
        this.charge = BigDecimal.valueOf(daysOfStorage)
                .multiply(BigDecimal.valueOf(amountInTons))
                .multiply(BigDecimal.valueOf(price));;
    }

    public LineItem(UUID uuid, String materialName, double amountInTons, LocalDateTime dateOfArrival, int daysOfStorage, BigDecimal charge, boolean activeForStorage, LocalDate endDate) {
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

    public void setActiveForStorage(boolean activeForStorage) {
        this.activeForStorage = activeForStorage;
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

    public void calculateCharge(BigDecimal pricePerTon) {
        if (endDate != null) {
            long daysStored = ChronoUnit.DAYS.between(dateOfArrival.toLocalDate(), endDate);
            this.charge = pricePerTon.multiply(BigDecimal.valueOf(amountInTons))
                    .multiply(BigDecimal.valueOf(daysStored));
        } else {
            // Still accruing, calculate up to today
            long daysStored = ChronoUnit.DAYS.between(dateOfArrival.toLocalDate(), LocalDate.now());
            this.charge = pricePerTon.multiply(BigDecimal.valueOf(amountInTons))
                    .multiply(BigDecimal.valueOf(daysStored));
        }
    }

    public void closeLine(LocalDate closeDate){
        this.activeForStorage = false;
        this.endDate = closeDate;
    }

    public void incrementDaysOfStorage(int price) {
        if (!activeForStorage){
            daysOfStorage++;
            if (charge == null) {
                charge = BigDecimal.ZERO;
            }
            charge = BigDecimal.valueOf(daysOfStorage)
                    .multiply(BigDecimal.valueOf(amountInTons))
                    .multiply(BigDecimal.valueOf(price));
        }
    }

    @Override
    public String toString() {
        return "LineItem{" +
                "uuid=" + uuid +
                ", materialName='" + materialName + '\'' +
                ", amountInTons=" + amountInTons +
                ", dateOfArrival=" + dateOfArrival +
                ", daysOfStorage=" + daysOfStorage +
                ", charge=" + charge +
                ", activeForStorage=" + activeForStorage +
                ", endDate=" + endDate +
                '}';
    }
}
