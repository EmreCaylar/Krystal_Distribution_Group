package be.kdg.prog6.landside.adapters.out.persistance.mappers;

import be.kdg.prog6.landside.adapters.out.db.entities.TruckJPAEntity;
import be.kdg.prog6.landside.domain.Truck;

// Mapper class to convert between Warehouse and WarehouseJPAEntity
public class TruckMapper {

    // Map from JPA entity to domain model
    public static Truck toDomain(TruckJPAEntity jpaEntity) {
        if (jpaEntity == null) {
            return null;
        }
        return new Truck(jpaEntity.getId(), jpaEntity.getLicensePlate(), jpaEntity.getGrossWeight(), jpaEntity.getNetWeight(), jpaEntity.isCompleted());
    }

    // Map from domain model to JPA entity
    public static TruckJPAEntity toJPAEntity(Truck truck) {
        if (truck == null) {
            return null;
        }
        return new TruckJPAEntity(truck.getId(), truck.getLicensePlate(), truck.getGrossWeight(), truck.getNetWeight(), truck.isCompleted());

    }
}
