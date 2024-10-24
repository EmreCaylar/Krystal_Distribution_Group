package be.kdg.prog6.landside.events;

import java.time.LocalDateTime;
import java.util.UUID;

public record WeighInEvent(UUID warehouseId, LocalDateTime time, float weight) implements Event {
}
