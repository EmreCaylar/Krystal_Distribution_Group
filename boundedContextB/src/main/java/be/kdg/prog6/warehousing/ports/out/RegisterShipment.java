package be.kdg.prog6.warehousing.ports.out;

import be.kdg.prog6.warehousing.ports.in.IncomingShipmentCommand;

public interface RegisterShipment {
    void saveShipment(IncomingShipmentCommand incomingShipmentCommand);
}
