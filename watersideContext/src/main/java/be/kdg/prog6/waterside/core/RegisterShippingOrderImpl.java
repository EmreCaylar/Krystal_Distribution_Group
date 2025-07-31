package be.kdg.prog6.waterside.core;

import be.kdg.prog6.waterside.domain.PurchaseOrder;
import be.kdg.prog6.waterside.domain.ShippingOrder;
import be.kdg.prog6.waterside.domain.exceptions.PurchaseOrderNotFoundException;
import be.kdg.prog6.waterside.events.ShipArrivalCommand;
import be.kdg.prog6.waterside.events.ShippingOrderRegisteredEvent;
import be.kdg.prog6.waterside.ports.in.RegisterShippingOrderUseCase;
import be.kdg.prog6.waterside.ports.out.PurchaseOrderLoadPort;
import be.kdg.prog6.waterside.ports.out.ShippingOrderLoadPort;
import be.kdg.prog6.waterside.ports.out.ShippingOrderSavePort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class RegisterShippingOrderImpl implements RegisterShippingOrderUseCase {
    private static final Logger log = LoggerFactory.getLogger(RegisterShippingOrderImpl.class);
    private final ShippingOrderLoadPort shippingOrderLoadPort;
    private final ShippingOrderSavePort shippingOrderSavePort;
    private final PurchaseOrderLoadPort purchaseOrderLoadPort;

    public RegisterShippingOrderImpl(ShippingOrderLoadPort shippingOrderLoadPort, ShippingOrderSavePort shippingOrderSavePort, PurchaseOrderLoadPort purchaseOrderLoadPort) {
        this.shippingOrderLoadPort = shippingOrderLoadPort;
        this.shippingOrderSavePort = shippingOrderSavePort;
        this.purchaseOrderLoadPort = purchaseOrderLoadPort;
    }

    @Override
    public ShippingOrderRegisteredEvent register(ShipArrivalCommand command) {
        PurchaseOrder po = purchaseOrderLoadPort.loadPurchaseOrderById(command.purchaseOrderId());
        if (po == null) {
            log.error("Purchase order with ID {} not found", command.purchaseOrderId());
            throw new PurchaseOrderNotFoundException("Purchase order does not exist");
        }
        ShippingOrder shippingOrder = new ShippingOrder();

        shippingOrder.arrivalRegistration(
                command.vesselId(),
                po,
                LocalDateTime.now()
        );

        if (shippingOrder.appointmentCheck()){
            log.info("Appointment check passed for shipping order: {}", shippingOrder);
        } else {
            log.warn("Appointment check failed for shipping order: {}", shippingOrder);
            throw new IllegalStateException("Appointment check failed");

        }


        shippingOrderSavePort.saveShippingOrder(shippingOrder);
        log.info("Shipping order: {}", shippingOrder);
        return new ShippingOrderRegisteredEvent();
    }
}
