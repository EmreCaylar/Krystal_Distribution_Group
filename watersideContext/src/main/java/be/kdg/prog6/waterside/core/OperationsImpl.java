package be.kdg.prog6.waterside.core;

import be.kdg.prog6.waterside.domain.ShippingOrder;
import be.kdg.prog6.waterside.domain.ShippingOrderStatus;
import be.kdg.prog6.waterside.events.OperationRequestCommand;
import be.kdg.prog6.waterside.ports.in.OperationsUseCase;
import be.kdg.prog6.waterside.ports.out.ShippingOrderLoadPort;
import be.kdg.prog6.waterside.ports.out.ShippingOrderSavePort;
import org.springframework.stereotype.Service;

@Service
public class OperationsImpl implements OperationsUseCase{
    private final ShippingOrderLoadPort shippingOrderLoadPort;
    private final ShippingOrderSavePort shippingOrderSavePort;

    public OperationsImpl(ShippingOrderLoadPort shippingOrderLoadPort, ShippingOrderSavePort shippingOrderSavePort) {
        this.shippingOrderLoadPort = shippingOrderLoadPort;
        this.shippingOrderSavePort = shippingOrderSavePort;
    }

    @Override
    public boolean startBunkeringAndInspection(OperationRequestCommand command) {
        ShippingOrder shippingOrder = shippingOrderLoadPort.loadShippingOrderById(command.shippingOrderId());

        shippingOrder.setStatus(ShippingOrderStatus.BUNKERING_AND_INSPECTION);
        if (shippingOrder.performInspection(command.inspectorSignature()) && shippingOrder.performBunkering()){
            shippingOrder.setStatus(ShippingOrderStatus.READY_FOR_LOADING);
        }
        shippingOrderSavePort.saveShippingOrder(shippingOrder);
        return shippingOrder.isReadyToLoad();
    }

    @Override
    public boolean signOffInspection(OperationRequestCommand command) {
        return false;
    }
}
