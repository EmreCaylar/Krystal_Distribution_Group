package be.kdg.prog6.waterside.ports.in;

import be.kdg.prog6.waterside.events.LoadingCompletedEvent;

public interface WrapUpLoadingShipUseCase {
    void WrapUpShip(LoadingCompletedEvent loadingCompletedEvent);
}
