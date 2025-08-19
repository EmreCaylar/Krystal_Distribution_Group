package be.kdg.prog6.warehousing.ports.in;

import be.kdg.prog6.warehousing.domain.Seller;
import be.kdg.prog6.warehousing.domain.Warehouse;

import java.util.List;
import java.util.Map;

public interface GetWarehousesUseCase {
    List<Warehouse>getAllWarehouses();
}
