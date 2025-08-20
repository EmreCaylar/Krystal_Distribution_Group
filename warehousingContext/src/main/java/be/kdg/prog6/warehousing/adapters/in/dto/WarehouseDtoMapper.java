package be.kdg.prog6.warehousing.adapters.in.dto;

import be.kdg.prog6.warehousing.domain.Warehouse;

import java.util.List;

public class WarehouseDtoMapper {
    public static WarehouseDto toDto(Warehouse warehouse) {
        return new WarehouseDto(
                warehouse.getWarehouseId().uuid(),
                warehouse.getCapacityInKT(),
                new RawMaterialDto(
                        warehouse.getRawMaterials().getName(),
                        warehouse.getRawMaterials().getPricePerTon()
                ),
                new SellerDto(
                        warehouse.getSellerId().getSellerUUID().uuid(),
                        warehouse.getSellerId().getName()
                ),
                warehouse.getCurrentStock(),
                warehouse.getActivityWindow().getActivities().stream().map(activity -> new ActivityDto(
                                activity.action().name(),  // or activity.action().toString()
                                activity.amount(),
                                activity.dateTime()
                        ))
                        .toList()
        );
    }
}
