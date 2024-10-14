package be.kdg.prog6.warehousing.adapters.in;
import be.kdg.prog6.common.events.EventCatalog;
import be.kdg.prog6.common.events.EventMessage;
import be.kdg.prog6.warehousing.domain.RawMaterial;
import be.kdg.prog6.warehousing.domain.RawMaterials;

public interface MaterialEventHandler<T extends RawMaterials>{

    boolean appliesTo(EventCatalog eventCatalog);

    default MaterialEventHandler<T> receive(EventMessage eventMessage) {
        //check if this is a duplicate message in the eventstore
        //if not handle the event
        return this;
    }

    RawMaterial map(String eventBody);

    void handle(RawMaterials eventBody);
}
