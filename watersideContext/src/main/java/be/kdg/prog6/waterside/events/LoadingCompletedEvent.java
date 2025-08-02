package be.kdg.prog6.waterside.events;

import java.time.Instant;
import java.util.UUID;

public record LoadingCompletedEvent(
        UUID shippingOrderId,
        double materialMaterialsLoaded,
        LoadingStatus status,
        Instant completedAt
) implements Event {}
