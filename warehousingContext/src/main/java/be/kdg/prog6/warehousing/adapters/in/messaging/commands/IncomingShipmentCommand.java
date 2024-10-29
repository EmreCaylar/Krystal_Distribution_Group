package be.kdg.prog6.warehousing.adapters.in.messaging.commands;

import be.kdg.prog6.warehousing.domain.Warehouse;

import java.time.LocalDateTime;
import java.util.UUID;

public record IncomingShipmentCommand(int amount, Warehouse.WarehouseUUID warehouse, LocalDateTime localDateTime) {

    public static IncomingShipmentCommand fromString(String deliveryEventString) {
        // Remove the prefix and braces
        deliveryEventString = deliveryEventString.replace("DeliveryEvent{", "").replace("}", "");

        // Initialize variables
        int amount = 0;
        Warehouse.WarehouseUUID warehouse = null;
        LocalDateTime localDateTime = LocalDateTime.now(); // Assuming current time as default

        // Split by commas to get key-value pairs
        String[] parts = deliveryEventString.split(", ");
        for (String part : parts) {
            String[] keyValue = part.split("=");
            String key = keyValue[0].trim();
            String value = keyValue[1].trim();

            switch (key) {
                case "amount" -> amount = Integer.parseInt(value);
                case "warehouse" -> warehouse = new Warehouse.WarehouseUUID(UUID.fromString(value));
                // If localDateTime is part of the string, add case here to parse it.
            }
        }

        // Return a new instance of IncomingShipmentCommand
        return new IncomingShipmentCommand(amount, warehouse, LocalDateTime.now());
    }
}
