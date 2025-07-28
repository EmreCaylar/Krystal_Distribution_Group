package be.kdg.prog6.landside.ports.in;

import be.kdg.prog6.landside.domain.PayloadDeliveryTicket;

public interface ConveyorUseCase {
    PayloadDeliveryTicket dropOffGoods(String licensplate);
}
