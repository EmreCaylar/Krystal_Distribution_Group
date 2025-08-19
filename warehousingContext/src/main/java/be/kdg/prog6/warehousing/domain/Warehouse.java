package be.kdg.prog6.warehousing.domain;

import com.fasterxml.jackson.annotation.JsonCreator;

import java.time.LocalDateTime;
import java.util.UUID;

public class Warehouse {
    private WarehouseUUID warehouseId;
    private int capacityInKT;
    private ActivityWindow activityWindow = new ActivityWindow();
    private RawMaterials rawMaterials;
    private Seller sellerId;


    public Warehouse() {
    }

    public Warehouse(WarehouseUUID uuid, int capacityInKT) {
        this.warehouseId = uuid;
        this.capacityInKT = capacityInKT;
    }


    public Warehouse(WarehouseUUID warehouseId, int capacityInKT, RawMaterials rawMaterials, Seller sellerId) {
        this.warehouseId = warehouseId;
        this.capacityInKT = capacityInKT;
        this.rawMaterials = rawMaterials;
        this.sellerId = sellerId;
    }


    public Seller getSellerId() {
        return sellerId;
    }

    public void setSellerId(Seller sellerId) {
        this.sellerId = sellerId;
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


    // Handle stock saving
    public WarehouseActivity saveStock(double amount) {
        WarehouseActivity activity = new WarehouseActivity(WarehouseAction.SAVED, amount, LocalDateTime.now());
        activityWindow.addActivity(activity);
        return activity;
    }

    // Handle stock selling
    public WarehouseActivity sellStock(double amount) {
        if (getCurrentStock() - amount < 0) {
            throw new IllegalArgumentException("Insufficient stock to sell.");
        }
        WarehouseActivity activity = new WarehouseActivity(WarehouseAction.SOLD, amount, LocalDateTime.now());
        activityWindow.addActivity(activity);
        return activity;
    }

public int getStock(){
    return activityWindow.calculateStorage();
}

    // Calculate current stock based on the activity history (event sourcing)
    public double getCurrentStock() {
        return activityWindow.getActivities().stream()
                .mapToDouble(activity -> activity.action() == WarehouseAction.SAVED ? activity.amount() : -activity.amount())
                .sum();
    }

    public ActivityWindow getActivityWindow() {
        return activityWindow;
    }

    @Override
    public String toString() {
        return "Warehouse{" +
                "warehouseId=" + warehouseId +
                ", materialPrice=" + rawMaterials.getPricePerTon() +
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

