package be.kdg.prog6.warehousing.adapters.out.persistance;

import be.kdg.prog6.warehousing.adapters.out.db.RawMaterialJPAEntity;
import be.kdg.prog6.warehousing.adapters.out.db.WarehouseJPAEntity;
import be.kdg.prog6.warehousing.domain.RawMaterials;
import be.kdg.prog6.warehousing.domain.Warehouse;

public class MaterialMapper {

    public static RawMaterials toDomain(RawMaterialJPAEntity rawMaterialJPAEntity) {
        return new RawMaterials(
                rawMaterialJPAEntity.getRawMaterialUUID(),
                rawMaterialJPAEntity.getName(),
                rawMaterialJPAEntity.getDescription(),
                rawMaterialJPAEntity.getStoragePricePerDay(),
                rawMaterialJPAEntity.getPricePerTon());
    }
}
