package be.kdg.prog6.warehousing.domain;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ActivityWindow {
    private static final Logger log = LoggerFactory.getLogger(ActivityWindow.class);
    private final List<WarehouseActivity> activities = new ArrayList<>();

    public LocalDateTime getStartTimestamp() {
        return activities.stream()
                .min(Comparator.comparing(WarehouseActivity::dateTime))
                .orElseThrow(IllegalStateException::new).dateTime();
    }

    public LocalDateTime getEndTimestamp() {
        return activities.stream()
                .max(Comparator.comparing(WarehouseActivity::dateTime))
                .orElseThrow(IllegalStateException::new)
                .dateTime();
    }

    public int calculateStorage() {
        int amount = 0;
        log.debug("activity: {}", activities);
        for (WarehouseActivity activity : activities) {
            if (activity.action() == WarehouseAction.SAVED) {
                log.debug("adding to warehouse in calculation: {}", activity.amount());
                amount += activity.amount();
            } else {
                log.debug("removing to warehouse in calculation: {}", activity.amount());
                amount -= activity.amount();
            }
        }
        return amount;
    }

    public boolean addActivity(WarehouseActivity activity){
        return activities.add(activity);
    }

    public List<WarehouseActivity> getActivities() {
        return activities;
    }

    public boolean add(WarehouseActivity warehouseActivity) {
        return activities.add(warehouseActivity);
    }
}
