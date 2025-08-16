package be.kdg.prog6.waterside.core;

import be.kdg.prog6.waterside.domain.ShippingOrder;
import be.kdg.prog6.waterside.events.LoadingCompletedEvent;
import be.kdg.prog6.waterside.events.LoadingStatus;
import be.kdg.prog6.waterside.events.PurchaseOrderInvoiceCommand;
import be.kdg.prog6.waterside.ports.in.WrapUpLoadingShipUseCase;
import be.kdg.prog6.waterside.ports.out.PublishPurchaseOrderPort;
import be.kdg.prog6.waterside.ports.out.ShippingOrderLoadPort;
import be.kdg.prog6.waterside.ports.out.ShippingOrderSavePort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class WrapUpLoadingShipImpl implements WrapUpLoadingShipUseCase {
    private static final Logger log = LoggerFactory.getLogger(WrapUpLoadingShipImpl.class);
    private final ShippingOrderLoadPort shippingOrderLoadPort;
    private final ShippingOrderSavePort shippingOrderSavePort;
    private final PublishPurchaseOrderPort publishPurchaseOrderPort;

    public WrapUpLoadingShipImpl(ShippingOrderLoadPort shippingOrderLoadPort, ShippingOrderSavePort shippingOrderSavePort, PublishPurchaseOrderPort publishPurchaseOrderPort) {
        this.shippingOrderLoadPort = shippingOrderLoadPort;
        this.shippingOrderSavePort = shippingOrderSavePort;
        this.publishPurchaseOrderPort = publishPurchaseOrderPort;
    }

    @Override
    public void WrapUpShip(LoadingCompletedEvent loadingCompletedEvent) {
        ShippingOrder shippingOrder = shippingOrderLoadPort.loadShippingOrderById(loadingCompletedEvent.shippingOrderId());
        log.error("wrapping up loading ship with ID {}. Status: {}",
                loadingCompletedEvent.shippingOrderId(), loadingCompletedEvent.status());
        if (loadingCompletedEvent.status() == LoadingStatus.SUCCESS) {
            shippingOrder.boatLoaded();
        }else {
            shippingOrder.boatFailedToLoad();
            log.error(
                    "Loading of ship with ID {} failed. Status: {}",
                    loadingCompletedEvent.shippingOrderId(),
                    loadingCompletedEvent.status());
        }
        shippingOrderSavePort.saveShippingOrder(shippingOrder);
        PurchaseOrderInvoiceCommand poCommand = new PurchaseOrderInvoiceCommand(
                shippingOrder.getPurchaseOrder().getSellerId(),
                shippingOrder.getPurchaseOrder().getBuyer().id(),
                shippingOrder.getPurchaseOrder().getMaterials().stream()
                        .map(line -> BigDecimal
                                .valueOf(line.pricePerTonn())
                                .multiply(BigDecimal.valueOf(line.amountInTons())))
                        .reduce(BigDecimal.ZERO, BigDecimal::add),
                shippingOrder.getExpectedTimeOfDeparture(),
                shippingOrder.getPurchaseOrder().getId()
        );
        publishPurchaseOrderPort.publishPurchaseOrderInvoiceCommand(poCommand);
    }
}
