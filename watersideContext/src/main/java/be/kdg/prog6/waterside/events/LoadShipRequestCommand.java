package be.kdg.prog6.waterside.events;

import be.kdg.prog6.waterside.domain.MaterialLine;
import be.kdg.prog6.waterside.domain.ShippingOrder;

import java.util.List;
import java.util.UUID;

public record LoadShipRequestCommand(
        UUID shippingOrderId,
        List<MaterialLine> materialLines,
        UUID sellerId
                                     ) {
}
