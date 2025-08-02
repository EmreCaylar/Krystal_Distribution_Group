package be.kdg.prog6.warehousing.ports.out;

import be.kdg.prog6.warehousing.events.LoadingCompletedEvent;

public interface PublishLoadingResult {
    void publishLoadingResultEvent(LoadingCompletedEvent loadingCompletedEvent);
}
