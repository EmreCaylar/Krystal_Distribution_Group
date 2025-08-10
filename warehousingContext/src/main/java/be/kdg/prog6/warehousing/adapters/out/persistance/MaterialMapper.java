package be.kdg.prog6.warehousing.adapters.out.persistance;

import be.kdg.prog6.warehousing.adapters.out.db.entity.RawMaterialJPAEntity;
import be.kdg.prog6.warehousing.domain.RawMaterials;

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
