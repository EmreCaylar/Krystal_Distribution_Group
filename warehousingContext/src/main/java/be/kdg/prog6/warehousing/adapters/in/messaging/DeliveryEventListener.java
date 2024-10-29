package be.kdg.prog6.warehousing.adapters.in.messaging;

import be.kdg.prog6.warehousing.adapters.in.messaging.commands.IncomingShipmentCommand;
import be.kdg.prog6.warehousing.adapters.in.messaging.commands.WeighInEvent;
import be.kdg.prog6.warehousing.ports.in.ReceiveShipmentUseCase;
import be.kdg.prog6.warehousing.ports.in.WarehouseCurrentCapacityUseCase;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class DeliveryEventListener {
    private static final Logger log = LoggerFactory.getLogger(DeliveryEventListener.class);
    private final ReceiveShipmentUseCase receiveShipmentUseCase;
    private final WarehouseCurrentCapacityUseCase warehouseCurrentCapacityUseCase;

    public static final String DELIVERY_EVENTS_QUEUE = "delivery-queue";

    public DeliveryEventListener(ReceiveShipmentUseCase receiveShipmentUseCase, WarehouseCurrentCapacityUseCase warehouseCurrentCapacityUseCase) {
        this.receiveShipmentUseCase = receiveShipmentUseCase;
        this.warehouseCurrentCapacityUseCase = warehouseCurrentCapacityUseCase;
    }

    @RabbitListener(queues = DELIVERY_EVENTS_QUEUE)
    String getEvent(String deliverEvent){
        log.error("received shipment continuing with processing........");
        IncomingShipmentCommand command = IncomingShipmentCommand.fromString(deliverEvent);
        receiveShipmentUseCase.receiveShipment(command);
        log.error(warehouseCurrentCapacityUseCase.getCapacityHistory(command.warehouse()).toString());

        return null;
    }
}
