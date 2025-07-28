package be.kdg.prog6.warehousing.domain;

import be.kdg.prog6.warehousing.adapters.out.db.RawMaterialJPAEntity;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.UUID;

public class Warehouse {
    private WarehouseUUID warehouseId;
    private int capacityInKT;
    private int currentStock;
    private ActivityWindow activityWindow = new ActivityWindow();
    private RawMaterials rawMaterials;


    public Warehouse(WarehouseUUID warehouseId, int capacityInKT, int currentStock) {
        this.warehouseId = warehouseId;
        this.capacityInKT = capacityInKT;
        this.currentStock = currentStock;
    }

    public Warehouse() {
    }

    public Warehouse(WarehouseUUID uuid, int capacityInKT) {
        this.warehouseId = uuid;
        this.capacityInKT = capacityInKT;
    }


    public Warehouse(WarehouseUUID warehouseId, int capacityInKT, int currentStock, RawMaterials rawMaterials) {
        this.warehouseId = warehouseId;
        this.capacityInKT = capacityInKT;
        this.currentStock = currentStock;
        this.rawMaterials = rawMaterials;
    }

    public RawMaterials getRawMaterials() {
        return rawMaterials;
    }

    public void setRawMaterials(RawMaterials rawMaterials) {
        this.rawMaterials = rawMaterials;
    }

    public WarehouseUUID getWarehouseId() {
        return warehouseId;
    }

    public void setWarehouseId(WarehouseUUID warehouseId) {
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
    public WarehouseActivity saveStock(int amount) {
        if (getCurrentStock() + amount > capacityInKT) {
            throw new IllegalArgumentException("Cannot save more stock than the warehouse capacity.");
        }
        WarehouseActivity activity = new WarehouseActivity(WarehouseAction.SAVED, amount, LocalDateTime.now());
        activityWindow.addActivity(activity);
        return activity;
    }

    // Handle stock selling
    public void sellStock(int amount) {
        if (getCurrentStock() - amount < 0) {
            throw new IllegalArgumentException("Insufficient stock to sell.");
        }
        WarehouseActivity activity = new WarehouseActivity(WarehouseAction.SOLD, amount, LocalDateTime.now());
        activityWindow.addActivity(activity);
    }

public int getStock(){
    return activityWindow.calculateStorage();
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

    public record WarehouseUUID(UUID uuid) {
        @JsonCreator
        public WarehouseUUID(String uuid) {
            this(UUID.fromString(uuid));
        }

        @Override
        public String toString() {
            return uuid.toString();
        }
    }

public void addWarehouseActivity(WarehouseActivity warehouseActivity){
    this.activityWindow.add(warehouseActivity);
}
}

