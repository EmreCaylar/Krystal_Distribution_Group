package be.kdg.prog6.landside.adapters.out.db.repositorties;

import be.kdg.prog6.landside.adapters.out.db.entities.PayloadDeliveryTicketJPAEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface PayloadDeliveryTicketRepository extends JpaRepository<PayloadDeliveryTicketJPAEntity, UUID> {
}
