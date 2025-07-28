package be.kdg.prog6.landside.ports.out;

import be.kdg.prog6.landside.domain.PayloadDeliveryTicket;

import java.util.UUID;

public interface LoadPDTPort {
    PayloadDeliveryTicket loadPDT(UUID pdtId);
}
