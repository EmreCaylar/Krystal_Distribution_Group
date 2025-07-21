package be.kdg.prog6.landside.adapters.in.messaging;

import be.kdg.prog6.common.events.WarehouseEvent;
import be.kdg.prog6.landside.adapters.out.messaging.commands.WarehouseCommand;
import be.kdg.prog6.landside.ports.in.MakeAppointmentUseCase;
import be.kdg.prog6.landside.ports.in.ProcessAppointmentUseCase;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class WarehouseCheckResponseListener {
    private static final String warehouseStockQueue = "warehouse-answer-queue";
    private final ProcessAppointmentUseCase processAppointmentUseCase;

    public WarehouseCheckResponseListener(ProcessAppointmentUseCase makeAppointmentUseCase) {
        this.processAppointmentUseCase = makeAppointmentUseCase;
    }

    @RabbitListener(queues = warehouseStockQueue)
    public void getWarehouseStock(WarehouseEvent command) {
        System.out.println("Received WarehouseCommand: " + command.toString());
        // Here you can process the command as needed
        // For example, you might want to log it or pass it to another service
        processAppointmentUseCase.processWarehouseCommand(command);
    }
}


