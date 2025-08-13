package be.kdg.prog6.warehousing.core;

import be.kdg.prog6.warehousing.domain.Warehouse;
import be.kdg.prog6.warehousing.domain.WarehouseActivity;
import be.kdg.prog6.warehousing.events.events.SellerWarehousesEvent;
import be.kdg.prog6.warehousing.ports.in.FetchDataForInvoicingUseCase;
import be.kdg.prog6.warehousing.ports.out.LoadSellersPort;
import be.kdg.prog6.warehousing.ports.out.PublishSellerInformationPort;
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
    private final PublishSellerInformationPort publishSellerInformationPort;

    public FetchDataForInvoicingImpl(LoadSellersPort sellersPort, WarehouseLoadPort warehouseLoadPort, PublishSellerInformationPort publishSellerInformationPort) {
        this.sellersPort = sellersPort;
        this.warehouseLoadPort = warehouseLoadPort;
        this.publishSellerInformationPort = publishSellerInformationPort;
    }

    @Override
    public void fetchData() {
        SellerWarehousesEvent warehouseInformation = warehouseLoadPort.LoadAllAndMap();
        log.info("SellerWarehousEvent before publishing: {}", warehouseInformation);
        publishSellerInformationPort.publish(warehouseInformation);
    }
}
