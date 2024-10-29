package be.kdg.prog6.landside.ports.out;

import be.kdg.prog6.landside.adapters.out.db.entities.PayloadDeliveryTicketJPAEntity;
import be.kdg.prog6.landside.domain.PayloadDeliveryTicket;

public interface ConveyorPort {
    PayloadDeliveryTicketJPAEntity savePDT(PayloadDeliveryTicket ticket);

}
