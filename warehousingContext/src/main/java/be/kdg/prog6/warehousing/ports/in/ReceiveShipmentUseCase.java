package be.kdg.prog6.warehousing.ports.in;

import be.kdg.prog6.warehousing.domain.Seller;
import be.kdg.prog6.warehousing.domain.Warehouse;
import be.kdg.prog6.warehousing.domain.RawMaterials;

import java.util.Optional;

public interface ReceiveShipmentUseCase {
    void receiveShipment(IncomingShipmentCommand incomingShipmentCommand);

    Optional<Warehouse> searchWarehouse(Seller.SellerUUID sellerUUID, String materials);

}
