package be.kdg.prog6.invoicing.domain;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
public class Invoice {
    private final UUID id;
    private final LocalDate startDate;
    private LocalDate endDate;
    private boolean isPaid;
    private final List<LineItem> lineItems = new ArrayList<>();

    public Invoice(LocalDate startDate) {
        this.id = UUID.randomUUID();
        this.startDate = startDate;
        this.isPaid = false;
    }

    public void addLineItem(LineItem item) {
        this.lineItems.add(item);
    }

    public BigDecimal getTotal() {
        return lineItems.stream()
                .map(LineItem::getCharge)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public void markAsPaid(LocalDate paymentDate) {
        this.isPaid = true;
        this.endDate = paymentDate;
    }

    public boolean isPaid() {
        return this.isPaid;
    }
}
