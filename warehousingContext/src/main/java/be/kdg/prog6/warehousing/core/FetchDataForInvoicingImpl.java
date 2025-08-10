package be.kdg.prog6.warehousing.core;

import be.kdg.prog6.warehousing.domain.Seller;
import be.kdg.prog6.warehousing.domain.Warehouse;
import be.kdg.prog6.warehousing.ports.in.FetchDataForInvoicingUseCase;
import be.kdg.prog6.warehousing.ports.out.LoadSellersPort;
import be.kdg.prog6.warehousing.ports.out.WarehouseLoadPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
public class FetchDataForInvoicingImpl implements FetchDataForInvoicingUseCase {
    private static final Logger log = LoggerFactory.getLogger(FetchDataForInvoicingImpl.class);
    private final LoadSellersPort sellersPort;
    private final WarehouseLoadPort warehouseLoadPort;

    public FetchDataForInvoicingImpl(LoadSellersPort sellersPort, WarehouseLoadPort warehouseLoadPort) {
        this.sellersPort = sellersPort;
        this.warehouseLoadPort = warehouseLoadPort;
    }

    @Override
    public void fetchData() {
        Map<UUID, List<Warehouse>> warehouses = warehouseLoadPort.LoadAllAndMap();
        warehouses.forEach((uuid, warehouses1) -> warehouses1.forEach(warehouse -> log.error("warehouse with id: {} has current stock of: {}", warehouse.getWarehouseId(), warehouse.getCurrentStock())));

    }
}
