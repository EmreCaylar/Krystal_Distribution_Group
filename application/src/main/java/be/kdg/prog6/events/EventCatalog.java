package be.kdg.prog6.events;


public enum EventCatalog {
    TRUCK_WEIGH_IN("Truck has been weighed in"),
    TRUCK_WEIGH_out("Truck has been weighed out");

    private final String description;

    EventCatalog(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}

