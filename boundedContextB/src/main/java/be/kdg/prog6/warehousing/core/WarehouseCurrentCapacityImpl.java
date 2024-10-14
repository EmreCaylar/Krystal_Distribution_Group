package be.kdg.prog6.warehousing.core;

import be.kdg.prog6.warehousing.domain.Warehouse;
import be.kdg.prog6.warehousing.domain.WarehouseActivity;
import be.kdg.prog6.warehousing.ports.in.WarehouseCurrentCapacityUseCase;
import be.kdg.prog6.warehousing.ports.out.WarehouseLoadPort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class WarehouseCurrentCapacityImpl implements WarehouseCurrentCapacityUseCase {
    private final WarehouseLoadPort warehouseLoadPort;

    public WarehouseCurrentCapacityImpl(WarehouseLoadPort warehouseLoadPort) {
        this.warehouseLoadPort = warehouseLoadPort;
    }

    @Override
    public int getCurrentCapacity(Warehouse.WarehouseUUID warehouseUUID) {
        Optional<Warehouse> warehouse =warehouseLoadPort.LoadWarehouseOfId(warehouseUUID);
        return warehouse.map(Warehouse::getStock).orElse(0);
    }

    @Override
    public List<WarehouseActivity> getCapacityHistory(Warehouse.WarehouseUUID warehouseUUID) {
        Optional<Warehouse> warehouse = warehouseLoadPort.LoadWarehouseOfId(warehouseUUID);
        return warehouse.get().getActivityWindow().getActivities();
    }
}
