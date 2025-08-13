package be.kdg.prog6.invoicing.ports.in;

import be.kdg.prog6.invoicing.events.SellerWarehousesEvent;

public interface CalculateDailyAmountUseCase {
    void calculateDailyAmount();
    void processReceivedData(SellerWarehousesEvent eventBody);
}
