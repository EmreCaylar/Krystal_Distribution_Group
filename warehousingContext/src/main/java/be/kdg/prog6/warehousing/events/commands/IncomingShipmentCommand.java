package be.kdg.prog6.warehousing.events.commands;

import be.kdg.prog6.warehousing.domain.Warehouse;
import be.kdg.prog6.warehousing.events.Event;

import java.time.LocalDateTime;
import java.util.UUID;

public record IncomingShipmentCommand(double amount, Warehouse.WarehouseUUID warehouse, LocalDateTime localDateTime) implements Event {

}
