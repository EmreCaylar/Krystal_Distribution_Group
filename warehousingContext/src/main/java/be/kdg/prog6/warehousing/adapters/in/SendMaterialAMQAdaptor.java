//package be.kdg.prog6.warehousing.adapters.in;
//
//import be.kdg.prog6.common.events.EventMessage;
//import be.kdg.prog6.warehousing.adapters.out.persistance.RawMaterialDTO;
//import be.kdg.prog6.warehousing.domain.RawMaterials;
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//import org.springframework.amqp.rabbit.annotation.RabbitListener;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.context.annotation.Conditional;
//import org.springframework.stereotype.Component;
//import org.springframework.stereotype.Controller;
//
//import java.util.List;
//
//
//@Component
//public class SendMaterialAMQAdaptor {
//
//    private final Logger LOGGER = LoggerFactory.getLogger(this.getClass());
//    private final List<MaterialEventHandler<? extends RawMaterials>> materialEventHandler;
//
//    @Autowired
//    public SendMaterialAMQAdaptor(List<MaterialEventHandler<? extends RawMaterials>> materialEventHandler) {
//        this.materialEventHandler = materialEventHandler;
//    }
//
////    @RabbitListener(queues = "MaterialQueue")
////    public RawMaterialDTO handleMaterialRequest(String materialId) {
////        // Fetch material by ID using the service and return MaterialDTO
//////        return materialEventHandler.getMaterialById(materialId);
////        return null;
////    }
//
////    @RabbitListener(queues = "MaterialQueue")
////    public void receiveEventMessage(EventMessage eventMessage) {
////        LOGGER.info(eventMessage.toString());
////        MaterialEventHandler.stream().filter(piggyBankEventHandler -> piggyBankEventHandler.appliesTo(eventMessage.getEventHeader().getEventType()))
////                .forEach(piggyBankEventHandler ->
////                        piggyBankEventHandler.receive(eventMessage).handle(piggyBankEventHandler.map(eventMessage.getEventBody())));
////    }
//}
