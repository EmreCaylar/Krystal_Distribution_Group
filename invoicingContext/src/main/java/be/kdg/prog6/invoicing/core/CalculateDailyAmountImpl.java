package be.kdg.prog6.invoicing.core;

import be.kdg.prog6.invoicing.ports.in.CalculateDailyAmountUseCase;
import be.kdg.prog6.invoicing.ports.out.SellerRequestPublisherPort;
import org.springframework.stereotype.Service;

@Service
public class CalculateDailyAmountImpl implements CalculateDailyAmountUseCase {
    private final SellerRequestPublisherPort sellerRequestPublisherPort;

    public CalculateDailyAmountImpl(SellerRequestPublisherPort sellerRequestPublisherPort) {
        this.sellerRequestPublisherPort = sellerRequestPublisherPort;
    }

    @Override
    public void calculateDailyAmount() {
        sellerRequestPublisherPort.publishSellerRequest();

    }
}
