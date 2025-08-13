package be.kdg.prog6.invoicing.adapters.out.db.repository;

import be.kdg.prog6.invoicing.adapters.out.db.entity.InvoiceJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.UUID;

public interface InvoiceRepository extends JpaRepository<InvoiceJpaEntity, UUID> {
    @Query("SELECT i FROM InvoiceJpaEntity i LEFT JOIN FETCH i.lineItems WHERE i.sellerId = :sellerId AND i.isPaid = false")
    InvoiceJpaEntity findUnpaidInvoiceWithLineItems(@Param("sellerId") UUID sellerId);
}
