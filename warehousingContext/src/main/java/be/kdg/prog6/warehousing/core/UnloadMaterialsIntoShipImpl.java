package be.kdg.prog6.warehousing.core;

import be.kdg.prog6.warehousing.events.commands.SaleCommand;
import be.kdg.prog6.warehousing.ports.in.UnloadMaterialsIntoShipUseCase;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class UnloadMaterialsIntoShipImpl implements UnloadMaterialsIntoShipUseCase {

    private static final Logger log = LoggerFactory.getLogger(UnloadMaterialsIntoShipImpl.class);

    @Override
    public void unloadMaterialsIntoShip(SaleCommand eventBody) {
        log.error("Received SaleCommand: {}. This is a placeholder implementation and should be replaced with actual business logic.",
            eventBody);

    }
}
