package be.kdg.prog6.boundedcontextB.ports.in;

import be.kdg.prog6.boundedcontextB.domain.Warehouse;

public record IncomingShipmentCommand(int amount, Warehouse warehouse) {
}
