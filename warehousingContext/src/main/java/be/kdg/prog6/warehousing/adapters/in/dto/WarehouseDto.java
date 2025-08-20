package be.kdg.prog6.warehousing.adapters.in.dto;

import java.util.List;
import java.util.UUID;

public record WarehouseDto(
        UUID warehouseId,
        int capacityInKT,
        RawMaterialDto rawMaterial,
        SellerDto seller,
        double currentCapacity,
        List<ActivityDto> activity
) {}