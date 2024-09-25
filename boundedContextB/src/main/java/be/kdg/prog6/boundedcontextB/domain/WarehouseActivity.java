package be.kdg.prog6.boundedcontextB.domain;

import java.time.LocalDateTime;

public record WarehouseActivity(WarehouseAction action, int amount, LocalDateTime dateTime) {
}
