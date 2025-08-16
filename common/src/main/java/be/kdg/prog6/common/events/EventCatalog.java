package be.kdg.prog6.common.events;


public enum EventCatalog {
    PURCHASE_ORDER_INVOICE_REQUEST("Purchase order invoice request"),
    SELLER_REQUEST("Seller Request Event"),
    SELLER_REQUEST_ANSWER("Seller Request Event answer"),
    LOADING_SHIP_STATUS("Status of loading the materials"),
    LOADING_SHIP_REQUEST("Loading Ship Request Event"),
    DELIVERY_CREATED("Delivery Created Event"),
    WAREHOUSE_SPACE_QUERY("Warehouse Space Query Event"),
    WAREHOUSE_SPACE_QUERY_ANSWER("Warehouse Space Query Event Answer"),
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

