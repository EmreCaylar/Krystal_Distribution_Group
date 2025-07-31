package be.kdg.prog6.waterside.core;

import be.kdg.prog6.waterside.domain.MaterialLine;
import be.kdg.prog6.waterside.domain.PurchaseOrder;
import be.kdg.prog6.waterside.domain.ShippingOrder;
import be.kdg.prog6.waterside.events.LoadShipRequestCommand;
import be.kdg.prog6.waterside.ports.in.LoadShipUseCase;
import be.kdg.prog6.waterside.ports.out.LoadingShipPublishPort;
import be.kdg.prog6.waterside.ports.out.PurchaseOrderLoadPort;
import be.kdg.prog6.waterside.ports.out.ShippingOrderLoadPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class LoadShipImpl implements LoadShipUseCase {
    private static final Logger log = LoggerFactory.getLogger(LoadShipImpl.class);
    private final ShippingOrderLoadPort shippingOrderLoadPort;
    private final PurchaseOrderLoadPort purchaseOrderLoadPort;
    private final LoadingShipPublishPort loadingShipPublishPort;

    public LoadShipImpl(ShippingOrderLoadPort shippingOrderLoadPort, PurchaseOrderLoadPort purchaseOrderLoadPort, LoadingShipPublishPort loadingShipPublishPort) {
        this.shippingOrderLoadPort = shippingOrderLoadPort;
        this.purchaseOrderLoadPort = purchaseOrderLoadPort;
        this.loadingShipPublishPort = loadingShipPublishPort;
    }

    @Override
    public void loadShipUseCase(UUID shippingOrderId) {
        ShippingOrder shippingOrder = shippingOrderLoadPort.loadShippingOrderById(shippingOrderId);
        PurchaseOrder purchaseOrder = purchaseOrderLoadPort.loadPurchaseOrderById(shippingOrder.getPurchaseOrder().getId());
        log.info("Loading ship with ID: {} for Purchase Order: {}", shippingOrderId, purchaseOrder.toString());

        LoadShipRequestCommand loadShipRequestCommand = new LoadShipRequestCommand(
                shippingOrder.getId().uuid(),
                purchaseOrder.getMaterials(),
                purchaseOrder.getSellerId());
        try {
            loadingShipPublishPort.publishLoadingShipEvent(loadShipRequestCommand);
        } catch (Exception e) {
            log.error("Failed to publish LoadShipRequestCommand for Shipping Order ID: {}. Error: {}", shippingOrderId, e.getMessage());
            throw new RuntimeException("Failed to publish load ship command", e);
        }
    }

}
