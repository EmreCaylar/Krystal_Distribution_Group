package be.kdg.prog6.invoicing.adapters.out.db.entity.mapper;

import be.kdg.prog6.invoicing.adapters.out.db.entity.InvoiceJpaEntity;
import be.kdg.prog6.invoicing.domain.Invoice;

import java.util.stream.Collectors;

public class InvoiceMapper {
    public static Invoice toDomain(InvoiceJpaEntity invoiceJpaEntity){
        return new Invoice(invoiceJpaEntity.getUuid(),
                invoiceJpaEntity.getStartDate(),
                invoiceJpaEntity.getEndDate(),
                invoiceJpaEntity.isPaid(),
                invoiceJpaEntity.getSellerId(),
                invoiceJpaEntity.getLineItems().stream()
                        .map(LineItemMapper::toDomain)
                        .collect(Collectors.toList()),
                invoiceJpaEntity.getPurchaseOrders().stream()
                        .map(PurchaseOrderMapper::toDomain)
                        .collect(Collectors.toList()));
    }
    public static InvoiceJpaEntity toJPA(Invoice invoice) {
        return new InvoiceJpaEntity(
                invoice.getId(),
                invoice.getStartDate(),
                invoice.getEndDate(),
                invoice.isPaid(),
                invoice.getSellerId(),
                invoice.getLineItems().stream()
                        .map(LineItemMapper::toJPA)
                        .collect(Collectors.toList()),
                invoice.getPurchaseOrderLines().stream()
                        .map(PurchaseOrderMapper::toJPA)
                        .collect(Collectors.toList())
        );
    }
}
