package be.kdg.prog6.landside.adapters.out.persistance.mappers;

import be.kdg.prog6.landside.adapters.out.db.entities.AppointmentJPAEntity;
import be.kdg.prog6.landside.adapters.out.db.entities.TruckJPAEntity;
import be.kdg.prog6.landside.domain.DeliveryAppointment;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AppointmentMapper {

    private static final Logger log = LoggerFactory.getLogger(AppointmentMapper.class);

    public static AppointmentJPAEntity toJPA(DeliveryAppointment deliveryAppointment, TruckJPAEntity truckJPA) {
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
                    deliveryAppointment.getTruckWeightOnDeparture(),
                    deliveryAppointment.getAppointmentStatus(),
                    deliveryAppointment.getPayloadDeliveryTicket() != null ? PayloadDeliveryTicketMapper.toJPA(deliveryAppointment.getPayloadDeliveryTicket()) : null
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
                    appointmentJPA.getWeightOnDeparture(),
                    appointmentJPA.getStatus(),
                    appointmentJPA.getPayloadDeliveryTicket() != null ? PayloadDeliveryTicketMapper.toDomain(appointmentJPA.getPayloadDeliveryTicket()) : null
            );
        }
}
