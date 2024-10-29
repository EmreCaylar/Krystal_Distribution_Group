package be.kdg.prog6.warehousing.ports.out;

import be.kdg.prog6.warehousing.adapters.in.messaging.commands.IncomingShipmentCommand;

public interface RegisterShipment {
    void saveShipment(IncomingShipmentCommand incomingShipmentCommand);
}
