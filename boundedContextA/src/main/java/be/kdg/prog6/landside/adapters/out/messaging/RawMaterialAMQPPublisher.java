package be.kdg.prog6.landside.adapters.out.messaging;

// In the Landside context

import be.kdg.prog6.landside.adapters.out.persistance.RawMaterialDTO;
import be.kdg.prog6.landside.ports.out.AppointmentPort;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import be.kdg.prog6.landside.adapters.config.RabbitMQTopology;
import org.slf4j.LoggerFactory;
import be.kdg.prog6.common.events.*;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.UUID;


@Component
public class RawMaterialAMQPPublisher {

    private static final Logger log = LoggerFactory.getLogger(RawMaterialAMQPPublisher.class);

    private final RabbitTemplate rabbitTemplate;
    private final ObjectMapper objectMapper;

    public RawMaterialAMQPPublisher(RabbitTemplate rabbitTemplate, ObjectMapper objectMapper) {
        this.rabbitTemplate = rabbitTemplate;
        this.objectMapper = objectMapper;
    }

    public void publishRawMaterial(RawMaterialDTO rawMaterialDTO) {
        log.info("Publishing event for raw material: Type = {}, Quantity = {}", rawMaterialDTO.getType(), rawMaterialDTO.getQuantity());

        var eventHeader = EventHeader.builder()
                .eventID(UUID.randomUUID())
                .eventCatalog(EventCatalog.AGENDA_ACTIVITY_CREATED) // Change this to your event catalog
                .build();

        try {
            // Create and send the message
            rabbitTemplate.convertAndSend(
                    RabbitMQTopology.RAW_MATERIAL_EVENTS_FAN_OUT, // Replace with your exchange
                    "raw.material.created", // Routing key
                    EventMessage.builder()
                            .eventHeader(eventHeader)
                            .eventBody(objectMapper.writeValueAsString(rawMaterialDTO))
                            .build()
            );
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Failed to serialize RawMaterialDTO", e);
        }
    }
}

