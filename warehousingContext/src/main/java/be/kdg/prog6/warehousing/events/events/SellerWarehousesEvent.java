package be.kdg.prog6.warehousing.events.events;

import be.kdg.prog6.warehousing.domain.WarehouseActivity;

import java.util.List;
import java.util.Map;
import java.util.UUID;

public class SellerWarehousesEvent {
    private Map<UUID, Map<UUID, WarehouseData>> sellerWarehouses;

    public SellerWarehousesEvent(Map<UUID, Map<UUID, WarehouseData>> sellerWarehouses) {
        this.sellerWarehouses = sellerWarehouses;
    }

    public Map<UUID, Map<UUID, WarehouseData>> getSellerWarehouses() {
        return sellerWarehouses;
    }

    public void setSellerWarehouses(Map<UUID, Map<UUID, WarehouseData>> sellerWarehouses) {
        this.sellerWarehouses = sellerWarehouses;
    }

    @Override
    public String toString() {
        return "SellerWarehousesEvent{" +
                "sellerWarehouses=" + sellerWarehouses +
                '}';
    }
}

