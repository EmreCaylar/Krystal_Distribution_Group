package be.kdg.prog6.warehousing.ports.in;

public interface ReceiveShipmentUseCase {
    void receiveShipment(IncomingShipmentCommand incomingShipmentCommand);

}
