package be.kdg.prog6.common.events;


public enum EventCatalog {
    AGENDA_ACTIVITY_CREATED("Agenda Activity Created Event"),
    APPOINTMENT_MADE("Appointment Made Event"),
    RAW_MATERIAL_UPDATED("Raw Material Updated Event"),
    TRUCK_CREATED("Truck Created Event");

    private final String description;

    EventCatalog(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}

