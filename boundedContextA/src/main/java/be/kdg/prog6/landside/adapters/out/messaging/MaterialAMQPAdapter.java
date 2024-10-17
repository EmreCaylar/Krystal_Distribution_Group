package be.kdg.prog6.landside.adapters.out.messaging;

import be.kdg.prog6.landside.adapters.out.persistance.RawMaterialDTO;
import be.kdg.prog6.landside.ports.out.MaterialPort;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class MaterialAMQPAdapter implements MaterialPort {
    private final RabbitTemplate rabbitTemplate;

    public MaterialAMQPAdapter(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    @Override
    public RawMaterialDTO getMaterialByName(String materialName) {
        // Send a message to ContextB via RabbitMQ
        return (RawMaterialDTO) rabbitTemplate.convertSendAndReceive("MaterialQueue", materialName);
    }
}
