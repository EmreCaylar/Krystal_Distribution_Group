package be.kdg.prog6.invoicing.events;

import be.kdg.prog6.invoicing.events.dto.WarehouseDto;

import java.util.Map;
import java.util.UUID;

public class SellerWarehousesEvent implements Event {
    private Map<UUID, Map<UUID, WarehouseDto>> sellerWarehouses;
    public SellerWarehousesEvent() {}


    @Override
    public String toString() {
        return "SellerWarehousesEvent{" +
                "sellerWarehouses=" + sellerWarehouses +
                '}';
    }

    public Map<UUID, Map<UUID, WarehouseDto>> getSellerWarehouses() {
        return sellerWarehouses;
    }

    public void setSellerWarehouses(Map<UUID, Map<UUID, WarehouseDto>> sellerWarehouses) {
        this.sellerWarehouses = sellerWarehouses;
    }

    public SellerWarehousesEvent(Map<UUID, Map<UUID, WarehouseDto>> sellerWarehouses) {
        this.sellerWarehouses = sellerWarehouses;
    }
}

