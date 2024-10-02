package be.kdg.prog6.warehousing.core;

import be.kdg.prog6.warehousing.ports.in.IncomingShipmentCommand;
import be.kdg.prog6.warehousing.ports.in.ReceiveShipmentUseCase;
import be.kdg.prog6.warehousing.ports.out.RegisterShipment;
import org.springframework.stereotype.Service;

@Service
public class IncomingShipmentImpl implements ReceiveShipmentUseCase {
    private final RegisterShipment registerShipment;

    public IncomingShipmentImpl(RegisterShipment registerShipment) {
        this.registerShipment = registerShipment;
    }

    @Override
    public void receiveShipment(IncomingShipmentCommand incomingShipmentCommand) {
        registerShipment.saveShipment();
    }
}
