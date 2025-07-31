package be.kdg.prog6.warehousing.ports.in;

import be.kdg.prog6.warehousing.events.commands.SaleCommand;

public interface UnloadMaterialsIntoShipUseCase {
    void unloadMaterialsIntoShip(SaleCommand eventBody);
}
