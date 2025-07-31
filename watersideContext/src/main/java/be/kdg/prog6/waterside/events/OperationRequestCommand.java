package be.kdg.prog6.waterside.events;

import java.time.LocalDateTime;
import java.util.UUID;

public record OperationRequestCommand(UUID shippingOrderId,
                                      String inspectorSignature,
                                      LocalDateTime bunkeringTime) {
}
