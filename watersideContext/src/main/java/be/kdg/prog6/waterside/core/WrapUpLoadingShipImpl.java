package be.kdg.prog6.waterside.core;

import be.kdg.prog6.waterside.domain.ShippingOrder;
import be.kdg.prog6.waterside.events.LoadingCompletedEvent;
import be.kdg.prog6.waterside.events.LoadingStatus;
import be.kdg.prog6.waterside.ports.in.WrapUpLoadingShipUseCase;
import be.kdg.prog6.waterside.ports.out.ShippingOrderLoadPort;
import be.kdg.prog6.waterside.ports.out.ShippingOrderSavePort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class WrapUpLoadingShipImpl implements WrapUpLoadingShipUseCase {
    private static final Logger log = LoggerFactory.getLogger(WrapUpLoadingShipImpl.class);
    private final ShippingOrderLoadPort shippingOrderLoadPort;
    private final ShippingOrderSavePort shippingOrderSavePort;

    public WrapUpLoadingShipImpl(ShippingOrderLoadPort shippingOrderLoadPort, ShippingOrderSavePort shippingOrderSavePort) {
        this.shippingOrderLoadPort = shippingOrderLoadPort;
        this.shippingOrderSavePort = shippingOrderSavePort;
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

    }
}
