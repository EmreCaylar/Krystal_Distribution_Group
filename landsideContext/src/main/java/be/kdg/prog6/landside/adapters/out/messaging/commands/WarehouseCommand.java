package be.kdg.prog6.landside.adapters.out.messaging.commands;

public class WarehouseCommand {
    String warehouseId;
    boolean hasSpace;

    public String getWarehouseId() {
        return warehouseId;
    }

    public void setWarehouseId(String warehouseId) {
        this.warehouseId = warehouseId;
    }

    public WarehouseCommand(String warehouseId, boolean hasSpace) {
        this.warehouseId = warehouseId;
        this.hasSpace = hasSpace;
    }

    public boolean isHasSpace() {
        return hasSpace;
    }

    public void setHasSpace(boolean hasSpace) {
        this.hasSpace = hasSpace;
    }

    // Static method to parse the WarehouseResponseCommand string
    public static WarehouseCommand fromString(String warehouseResponseString) {
        // Remove the prefix and braces
        warehouseResponseString = warehouseResponseString.replace("WarehouseEvent{", "").replace("}", "");

        // Split the string by commas
        String[] parts = warehouseResponseString.split(", ");

        String warehouseId = null;
        boolean hasSpace = false;

        // Iterate through each part and extract key-value pairs
        for (String part : parts) {
            String[] keyValue = part.split("=");
            String key = keyValue[0].trim();
            String value = keyValue[1].trim();

            switch (key) {
                case "warehouseId":
                    warehouseId = value; // Convert to UUID
                    break;
                case "hasSpace":
                    hasSpace = Boolean.parseBoolean(value); // Convert to boolean
                    break;
            }
        }

        // Return a new instance of WarehouseResponseCommand
        return new WarehouseCommand(warehouseId, hasSpace);
    }

    @Override
    public String toString() {
        return "WarehouseCommand{" +
                "warehouseId='" + warehouseId + '\'' +
                ", hasSpace=" + hasSpace +
                '}';
    }
}
