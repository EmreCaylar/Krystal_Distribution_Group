package be.kdg.prog6.warehousing.adapters.in;

import be.kdg.prog6.common.events.EventCatalog;
import be.kdg.prog6.common.events.EventMessage;
import be.kdg.prog6.warehousing.events.Event;

public interface EventHandler<T extends Event> {
    boolean appliesTo(EventCatalog eventCatalog);

    default EventHandler<T> receive(EventMessage eventMessage) {
        //check if this is a duplicate message in the eventstore
        //if not handle the event
        return this;
    }

    Event map(String eventBody);

    void handle(Event eventBody);

}
