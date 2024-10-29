//package be.kdg.prog6.landside.adapters.in.messaging;
//
//import be.kdg.prog6.landside.ports.in.MakeAppointmentUseCase;
//import org.springframework.amqp.rabbit.annotation.RabbitListener;
//import org.springframework.stereotype.Component;
//
//@Component
//public class WarehouseCapacityListener {
//    private static final String warehouseInfoQueue = "warehouseInfoQueue";
//    private final MakeAppointmentUseCase makeAppointmentUseCase;
//
//    public WarehouseCapacityListener(MakeAppointmentUseCase makeAppointmentUseCase) {
//        this.makeAppointmentUseCase = makeAppointmentUseCase;
//    }
//
//    @RabbitListener(queues = warehouseInfoQueue)
//    void getEvent(WarehouseEvent warehouseEvent){
//        WarehouseCommand command = new WarehouseCommand(
//                warehouseEvent.warehouseId,
//                warehouseEvent.warehouseName,
//                warehouseEvent.hasSpace
//        );
////        wareHouseUseCase.getCurrentCapacityPercentage(command);
//        makeAppointmentUseCase.createAppointmentListen(command);
//    }
//}
