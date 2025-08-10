package be.kdg.prog6.warehousing.adapters.out.persistance;

import be.kdg.prog6.warehousing.adapters.out.db.entity.WarehouseJPAEntity;
import be.kdg.prog6.warehousing.domain.Warehouse;

public class WarehouseMapper {

//    public static WarehouseJPAEntity toJPA(DeliveryAppointment deliveryAppointment, TruckJPAEntity truckJPA) {
//        return new AppointmentJPAEntity(
//                deliveryAppointment.getAppointmentId(),
//                deliveryAppointment.getAppointmentTime(),
//                truckJPA
//        );
//    }

    public static Warehouse toDomain(WarehouseJPAEntity warehouseJPAEntity) {
        return new Warehouse(
                new Warehouse.WarehouseUUID(
                warehouseJPAEntity.getWarehouseUUID()),
                warehouseJPAEntity.getCapacityInKT(),
                warehouseJPAEntity.getCurrentStock(),
                MaterialMapper.toDomain(warehouseJPAEntity.getMaterial()));
    }
}
