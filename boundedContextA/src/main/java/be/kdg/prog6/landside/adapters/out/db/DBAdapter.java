package be.kdg.prog6.landside.adapters.out.db;

import be.kdg.prog6.landside.domain.DeliveryAppointment;
import be.kdg.prog6.landside.ports.out.SaveMadeAppointment;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

@Repository
public class DBAdapter implements SaveMadeAppointment {
    private final AppointmentRepository appointmentRepository;

    private Logger logger = LoggerFactory.getLogger(this.getClass());


    public DBAdapter(AppointmentRepository appointmentRepository) {
        this.appointmentRepository = appointmentRepository;
    }

    @Override
    public void SaveAppointment(DeliveryAppointment deliveryAppointment) {
        logger.error("ID: {}, Date: {}", deliveryAppointment.getAppointmentId(), deliveryAppointment.getAppointmentTime());

        AppointmentJPAEntity appointmentJPA = new AppointmentJPAEntity(deliveryAppointment.getAppointmentId(), deliveryAppointment.getAppointmentTime());
        appointmentRepository.save(appointmentJPA);
    }
}
