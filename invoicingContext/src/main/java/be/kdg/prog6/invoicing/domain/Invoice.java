package be.kdg.prog6.invoicing.domain;

import java.util.List;
import java.util.UUID;

public class Invoice {
    private UUID uuid;
    private List<LineItem> items;
    private float total;

    public Invoice(List<LineItem> items, float total) {
        this.items = items;
        this.total = total;
    }

    public UUID getUuid() {
        return uuid;
    }

    public void setUuid(UUID uuid) {
        this.uuid = uuid;
    }

    @Override
    public String toString() {
        return "Invoice{" +
                "uuid=" + uuid +
                ", items=" + items +
                ", total=" + total +
                '}';
    }
}
