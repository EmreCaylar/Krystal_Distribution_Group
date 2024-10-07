package be.kdg.prog6.landside.adapters.config;

import org.springframework.stereotype.Component;

@Component
public class RabbitMQTopology {
        public static final String AGENDA_ACTIVITY_EVENTS_FAN_OUT = "agenda.activity.events.fanout";
        public static final String RAW_MATERIAL_EVENTS_FAN_OUT = "raw.material.events.fanout";
        // Add more exchange names as needed

}
