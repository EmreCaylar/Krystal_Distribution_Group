package be.kdg.prog6.warehousing.domain;

import java.time.LocalDateTime;
import java.util.UUID;

public class Warehouse {
    private UUID warehouseId = UUID.randomUUID();
    private int capacityInKT;
    private int currentStock;
    private ActivityWindow activityWindow = new ActivityWindow();


    public Warehouse(UUID warehouseId, int capacityInKT, int currentStock) {
        this.warehouseId = warehouseId;
        this.capacityInKT = capacityInKT;
        this.currentStock = currentStock;
    }

    public Warehouse() {
    }

    public Warehouse(UUID uuid, int capacityInKT) {
        this.warehouseId = uuid;
        this.capacityInKT = capacityInKT;
    }

    public UUID getWarehouseId() {
        return warehouseId;
    }

    public void setWarehouseId(UUID warehouseId) {
        this.warehouseId = warehouseId;
    }

    public int getCapacityInKT() {
        return capacityInKT;
    }

    public void setCapacityInKT(int capacityInKT) {
        this.capacityInKT = capacityInKT;
    }


    public void setCurrentStock(int currentStock) {
        this.currentStock = currentStock;
    }

    // Handle stock saving
    public void saveStock(int amount) {
        if (getCurrentStock() + amount > capacityInKT) {
            throw new IllegalArgumentException("Cannot save more stock than the warehouse capacity.");
        }
        WarehouseActivity activity = new WarehouseActivity(WarehouseAction.SAVED, amount, LocalDateTime.now());
        activityWindow.addActivity(activity);
    }

    // Handle stock selling
    public void sellStock(int amount) {
        if (getCurrentStock() - amount < 0) {
            throw new IllegalArgumentException("Insufficient stock to sell.");
        }
        WarehouseActivity activity = new WarehouseActivity(WarehouseAction.SOLD, amount, LocalDateTime.now());
        activityWindow.addActivity(activity);
    }

    // Calculate current stock based on the activity history (event sourcing)
    public int getCurrentStock() {
        return activityWindow.getActivities().stream()
                .mapToInt(activity -> activity.action() == WarehouseAction.SAVED ? activity.amount() : -activity.amount())
                .sum();
    }

    public ActivityWindow getActivityWindow() {
        return activityWindow;
    }

    @Override
    public String toString() {
        return "Warehouse{" +
                "warehouseId=" + warehouseId +
                ", capacityInKT=" + capacityInKT +
                ", currentStock=" + currentStock +
                '}';
    }
}
