package be.kdg.prog6.landside.adapters.out.persistance;

import be.kdg.prog6.landside.adapters.out.db.AppointmentJPAEntity;
import be.kdg.prog6.landside.adapters.out.db.TruckJPAEntity;
import be.kdg.prog6.landside.domain.DeliveryAppointment;
import be.kdg.prog6.landside.domain.Truck;

import java.time.LocalDateTime;
import java.util.UUID;

public class AppointmentMapper {

        public static AppointmentJPAEntity toJPA(DeliveryAppointment deliveryAppointment, TruckJPAEntity truckJPA) {
            return new AppointmentJPAEntity(
                    deliveryAppointment.getAppointmentId(),
                    deliveryAppointment.getAppointmentTime(),
                    truckJPA,
                    deliveryAppointment.getActualArrivalTime(),
                    deliveryAppointment.getDepartureTime(),
                    deliveryAppointment.getMaterialToBeDelivered(),
                    deliveryAppointment.getDesignatedWarehouse(),
                    deliveryAppointment.getTruckWeightOnArrival(),
                    deliveryAppointment.getNetWeightDelivered()
            );
        }

        public static DeliveryAppointment toDomain(AppointmentJPAEntity appointmentJPA) {
            return new DeliveryAppointment(
                    appointmentJPA.getAppointment(),
                    TruckMapper.toDomain(appointmentJPA.getTruck()),
                    appointmentJPA.getDateTime(),
                    appointmentJPA.isCompleted(),
                    appointmentJPA.getDesignatedWarehouse()
            );
        }
}
