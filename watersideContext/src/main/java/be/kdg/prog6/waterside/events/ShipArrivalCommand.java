package be.kdg.prog6.waterside.events;

import java.time.LocalDateTime;
import java.util.UUID;

public record ShipArrivalCommand(UUID vesselId,
                                 UUID purchaseOrderId,
                                 LocalDateTime arrivalTime) {
}
