package be.kdg.prog6.warehousing.ports.in;

import be.kdg.prog6.warehousing.domain.Warehouse;

import java.time.LocalDateTime;

public record IncomingShipmentCommand(int amount, Warehouse.WarehouseUUID warehouse, LocalDateTime localDateTime) {
}
