package be.kdg.prog6.invoicing.events.dto;

import java.time.LocalDateTime;

public class WarehouseActivityDto {
    private String action;
    private double amount;
    private LocalDateTime dateTime;

    public WarehouseActivityDto(String action, double amount, LocalDateTime dateTime) {
        this.action = action;
        this.amount = amount;
        this.dateTime = dateTime;
    }

    public WarehouseActivityDto() {
    }

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public void setDateTime(LocalDateTime dateTime) {
        this.dateTime = dateTime;
    }

    @Override
    public String toString() {
        return "WarehouseActivityDto{" +
                "action='" + action + '\'' +
                ", amount=" + amount +
                ", dateTime=" + dateTime +
                '}';
    }
}
