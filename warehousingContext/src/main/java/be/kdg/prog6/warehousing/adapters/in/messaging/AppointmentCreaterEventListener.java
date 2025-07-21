package be.kdg.prog6.warehousing.adapters.in.messaging;

import be.kdg.prog6.common.events.AppointmentEvent;
import be.kdg.prog6.warehousing.adapters.in.messaging.commands.WeighInEvent;
import be.kdg.prog6.warehousing.ports.in.WarehouseCurrentCapacityUseCase;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class AppointmentCreaterEventListener {
    private static final String truckWeightedInQueue = "warehouse-queue";
    private static final String truckWeightedOutQueue = "truckWeightedOutQueue";
    private static final Logger log = LoggerFactory.getLogger(AppointmentCreaterEventListener.class);
    private final WarehouseCurrentCapacityUseCase wareHouseUseCase;

    public AppointmentCreaterEventListener(WarehouseCurrentCapacityUseCase wareHouseUseCase) {
        this.wareHouseUseCase = wareHouseUseCase;
    }


//    @RabbitListener(queues = truckWeightedInQueue)
//    String getEvent(String deliverEvent){
//        WeighInEvent command = WeighInEvent.fromString(deliverEvent);
//
//        System.out.println("Received Event Data: " + deliverEvent); // Debugging output
//        return wareHouseUseCase.getCurrentCapacityPercentage(command).toString();
//    }

    @RabbitListener(queues = truckWeightedInQueue)
    public void getEvent(AppointmentEvent deliveryEvent) {
        log.error("Received WeighInEvent: {}", deliveryEvent.toString());
    System.out.println("capacity: " + wareHouseUseCase.getCurrentCapacityPercentage(deliveryEvent));

}

}
