package be.kdg.prog6.landside.adapters.out.persistance.mappers;

import be.kdg.prog6.landside.adapters.out.db.entities.PayloadDeliveryTicketJPAEntity;
import be.kdg.prog6.landside.domain.PayloadDeliveryTicket;

public class PayloadDeliveryTicketMapper {

    public static PayloadDeliveryTicketJPAEntity toJPA(PayloadDeliveryTicket ticket) {
        return new PayloadDeliveryTicketJPAEntity(
                ticket.getPDTId(),
                ticket.getMaterial(),
                ticket.getTimeOfDelivery(),
                ticket.getWarehouseId(),
                ticket.getAmount()
        );
    }

    public static PayloadDeliveryTicket toDomain(PayloadDeliveryTicketJPAEntity entity) {
        return new PayloadDeliveryTicket(
                entity.getPDTId(),
                entity.getMaterial(),
                entity.getTimeOfDelivery(),
                entity.getWarehouseId(),
                entity.getWeight()
        );
    }
}
