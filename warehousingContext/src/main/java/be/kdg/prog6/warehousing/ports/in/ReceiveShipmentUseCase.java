package be.kdg.prog6.warehousing.ports.in;

import be.kdg.prog6.warehousing.adapters.in.messaging.commands.IncomingShipmentCommand;
import be.kdg.prog6.warehousing.domain.Seller;
import be.kdg.prog6.warehousing.domain.Warehouse;

import java.util.Optional;

public interface ReceiveShipmentUseCase {
    boolean receiveShipment(IncomingShipmentCommand incomingShipmentCommand);

    Optional<Warehouse> searchWarehouse(Seller.SellerUUID sellerUUID, String materials);

}
