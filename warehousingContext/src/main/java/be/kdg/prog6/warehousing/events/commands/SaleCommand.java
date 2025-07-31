package be.kdg.prog6.warehousing.events.commands;

import be.kdg.prog6.warehousing.events.Event;

import java.util.List;
import java.util.UUID;

public record SaleCommand(UUID shippingOrderId,
                          List<MaterialLine> materialLines,
                          UUID sellerId) implements Event {
    public record MaterialLine(String material, double amountInTons, double pricePerTonn) {}
}
