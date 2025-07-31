package be.kdg.prog6.waterside.ports.out;

import be.kdg.prog6.waterside.events.LoadShipRequestCommand;

public interface LoadingShipPublishPort {
    void publishLoadingShipEvent(LoadShipRequestCommand loadShipRequestCommand);
}
