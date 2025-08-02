package be.kdg.prog6.warehousing.domain;

import java.time.LocalDateTime;

public record WarehouseActivity(WarehouseAction action, double amount, LocalDateTime dateTime) {
}
