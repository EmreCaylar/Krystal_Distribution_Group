package be.kdg.prog6.warehousing.ports.out;

import be.kdg.prog6.warehousing.domain.Warehouse;
import be.kdg.prog6.warehousing.domain.WarehouseActivity;
import be.kdg.prog6.warehousing.events.events.SellerWarehousesEvent;

import java.util.List;
import java.util.Map;
import java.util.UUID;

public interface PublishSellerInformationPort {
    void publish(SellerWarehousesEvent information);
}
