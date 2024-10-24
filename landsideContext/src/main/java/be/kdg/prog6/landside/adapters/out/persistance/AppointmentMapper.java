package be.kdg.prog6.landside.adapters.out.persistance;

import be.kdg.prog6.landside.adapters.out.db.AppointmentJPAEntity;
import be.kdg.prog6.landside.adapters.out.db.TruckJPAEntity;
import be.kdg.prog6.landside.domain.DeliveryAppointment;
import be.kdg.prog6.landside.domain.Truck;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDateTime;
import java.util.UUID;

public class AppointmentMapper {

    private static final Logger log = LoggerFactory.getLogger(AppointmentMapper.class);

    public static AppointmentJPAEntity toJPA(DeliveryAppointment deliveryAppointment, TruckJPAEntity truckJPA) {
            log.error("Amount to deliver: {}", deliveryAppointment.getAmountToBeDelivered());
            return new AppointmentJPAEntity(
                    deliveryAppointment.getAppointmentId(),
                    truckJPA,
                    deliveryAppointment.getMaterialToBeDelivered(),
                    deliveryAppointment.getAmountToBeDelivered(),
                    deliveryAppointment.getAppointmentTime(),
                    deliveryAppointment.getActualArrivalTime(),
                    deliveryAppointment.getDepartureTime(),
                    deliveryAppointment.getTruckWeightOnArrival(),
                    deliveryAppointment.getNetWeightDelivered(),
                    deliveryAppointment.isCompleted(),
                    deliveryAppointment.getDesignatedWarehouse(),
                    deliveryAppointment.isOnSite(),
                    deliveryAppointment.getTruckWeightOnDeparture()
            );
        }

        public static DeliveryAppointment toDomain(AppointmentJPAEntity appointmentJPA) {
            return new DeliveryAppointment(
                    appointmentJPA.getAppointment(),
                    TruckMapper.toDomain(appointmentJPA.getTruck()),
                    appointmentJPA.getAmountToBeDelivered(),
                    appointmentJPA.getMaterial(),
                    appointmentJPA.getDateTime(),
                    appointmentJPA.getActualArrivalTime(),
                    appointmentJPA.getDepartureTime(),
                    appointmentJPA.getTruckWeightOnArrival(),
                    appointmentJPA.getNetWeightDelivered(),
                    appointmentJPA.isCompleted(),
                    appointmentJPA.getDesignatedWarehouse(),
                    appointmentJPA.isOnSite(),
                    appointmentJPA.getWeightOnDeparture()
            );
        }
}
