//package be.kdg.prog6.landside.adapters.in.messaging;
//
//import java.util.UUID;
//
//public class WarehouseEvent {
//    UUID warehouseId;
//    boolean hasSpace;
//
//    public UUID getWarehouseId() {
//        return warehouseId;
//    }
//
//    public void setWarehouseId(UUID warehouseId) {
//        this.warehouseId = warehouseId;
//    }
//
//    public WarehouseEvent(UUID warehouseId, boolean hasSpace) {
//        this.warehouseId = warehouseId;
//        this.hasSpace = hasSpace;
//    }
//
//    public boolean isHasSpace() {
//        return hasSpace;
//    }
//
//    public void setHasSpace(boolean hasSpace) {
//        this.hasSpace = hasSpace;
//    }
//    // Static method to parse the WarehouseResponseCommand string
//    public static WarehouseEvent fromString(String warehouseResponseString) {
//        // Remove the prefix and braces
//        warehouseResponseString = warehouseResponseString.replace("WarehouseEvent{", "").replace("}", "");
//
//        // Split the string by commas
//        String[] parts = warehouseResponseString.split(", ");
//
//        UUID warehouseId = null;
//        boolean hasSpace = false;
//
//        // Iterate through each part and extract key-value pairs
//        for (String part : parts) {
//            String[] keyValue = part.split("=");
//            String key = keyValue[0].trim();
//            String value = keyValue[1].trim();
//
//            switch (key) {
//                case "warehouseId":
//                    warehouseId = UUID.fromString(value); // Convert to UUID
//                    break;
//                case "hasSpace":
//                    hasSpace = Boolean.parseBoolean(value); // Convert to boolean
//                    break;
//            }
//        }
//
//        // Return a new instance of WarehouseResponseCommand
//        return new WarehouseEvent(warehouseId, hasSpace);
//    }
//}
//
