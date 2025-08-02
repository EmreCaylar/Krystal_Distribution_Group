package be.kdg.prog6.warehousing.events;

import java.time.Instant;
import java.util.UUID;

public record LoadingCompletedEvent(
        UUID shippingOrderId,
        double materialMaterialsLoaded,
        LoadingStatus status,
        Instant completedAt
) {}
