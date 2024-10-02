package be.kdg.prog6.warehousing.ports.in;

import be.kdg.prog6.warehousing.domain.Warehouse;

public record IncomingShipmentCommand(int amount, Warehouse warehouse) {
}
