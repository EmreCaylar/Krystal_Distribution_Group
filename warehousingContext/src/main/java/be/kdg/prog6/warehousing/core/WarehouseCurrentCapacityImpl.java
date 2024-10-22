package be.kdg.prog6.warehousing.core;

import be.kdg.prog6.warehousing.domain.Warehouse;
import be.kdg.prog6.warehousing.domain.WarehouseActivity;
import be.kdg.prog6.warehousing.ports.in.WarehouseCurrentCapacityUseCase;
import be.kdg.prog6.warehousing.ports.out.WarehouseLoadPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class WarehouseCurrentCapacityImpl implements WarehouseCurrentCapacityUseCase {
    private static final Logger log = LoggerFactory.getLogger(WarehouseCurrentCapacityImpl.class);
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

    @Override
    public double getCurrentCapacityPercentage(Warehouse.WarehouseUUID warehouseUUID) {
        Optional<Warehouse> warehouse = warehouseLoadPort.LoadWarehouseOfId(warehouseUUID);
        log.error("sdisjdoijs {}", warehouse);
//        int currentCap = warehouse.map(Warehouse::getStock).orElse(0);
        int currentCap = warehouse.get().getStock();
        log.error("sdisjdoijs {}", currentCap);
        return (double) currentCap / warehouse.get().getCapacityInKT();
    }


}
