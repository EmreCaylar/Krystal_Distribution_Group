package be.kdg.prog6.warehousing.ports.out;

import be.kdg.prog6.warehousing.events.commands.IncomingShipmentCommand;

public interface RegisterShipment {
    void saveShipment(IncomingShipmentCommand incomingShipmentCommand);
}
