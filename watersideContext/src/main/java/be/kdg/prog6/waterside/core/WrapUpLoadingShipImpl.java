package be.kdg.prog6.waterside.core;

import be.kdg.prog6.waterside.domain.ShippingOrder;
import be.kdg.prog6.waterside.events.LoadingCompletedEvent;
import be.kdg.prog6.waterside.events.LoadingStatus;
import be.kdg.prog6.waterside.ports.in.WrapUpLoadingShipUseCase;
import be.kdg.prog6.waterside.ports.out.ShippingOrderLoadPort;
import be.kdg.prog6.waterside.ports.out.ShippingOrderSavePort;
import org.springframework.stereotype.Service;

@Service
public class WrapUpLoadingShipImpl implements WrapUpLoadingShipUseCase {
    private final ShippingOrderLoadPort shippingOrderLoadPort;
    private final ShippingOrderSavePort shippingOrderSavePort;

    public WrapUpLoadingShipImpl(ShippingOrderLoadPort shippingOrderLoadPort, ShippingOrderSavePort shippingOrderSavePort) {
        this.shippingOrderLoadPort = shippingOrderLoadPort;
        this.shippingOrderSavePort = shippingOrderSavePort;
    }

    @Override
    public void WrapUpShip(LoadingCompletedEvent loadingCompletedEvent) {
        ShippingOrder shippingOrder = shippingOrderLoadPort.loadShippingOrderById(loadingCompletedEvent.shippingOrderId());
        if (loadingCompletedEvent.status() == LoadingStatus.SUCCESS) {
            shippingOrder.boatLoaded();
        }else {
            shippingOrder.boatFailedToLoad();
        }
        shippingOrderSavePort.saveShippingOrder(shippingOrder);

    }
}
