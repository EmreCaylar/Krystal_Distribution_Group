package be.kdg.prog6.warehousing.core;

import be.kdg.prog6.warehousing.domain.Seller;
import be.kdg.prog6.warehousing.domain.Warehouse;
import be.kdg.prog6.warehousing.ports.in.GetWarehousesUseCase;
import be.kdg.prog6.warehousing.ports.out.WarehouseLoadPort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class GetWarehousesImpl implements GetWarehousesUseCase {
    private final WarehouseLoadPort warehouseLoadPort;

    public GetWarehousesImpl(WarehouseLoadPort warehouseLoadPort) {
        this.warehouseLoadPort = warehouseLoadPort;
    }

    @Override
    public List<Warehouse>getAllWarehouses() {
        return warehouseLoadPort.LoadAllWarehouses();
    }
}
