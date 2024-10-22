package be.kdg.prog6.warehousing.adapters.out.persistance;

import be.kdg.prog6.warehousing.core.MaterialManagementImpl;
import be.kdg.prog6.warehousing.domain.RawMaterials;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class RabbitMQListener {
private final MaterialManagementImpl materialManagement;

    public RabbitMQListener(MaterialManagementImpl materialManagement) {
        this.materialManagement = materialManagement;
    }

//    @RabbitListener(queues = "MaterialQueue")
//    public Optional<RawMaterials> handleMaterialRequest(String materialName) {
//        // Fetch material by ID using the service and return MaterialDTO
//        return materialManagement.getAllMaterials().stream().filter(material -> material.getName().equalsIgnoreCase(materialName)).findFirst();
//    }
}
