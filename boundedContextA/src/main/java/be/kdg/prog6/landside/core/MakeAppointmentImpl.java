package be.kdg.prog6.landside.core;

import be.kdg.prog6.landside.domain.DeliveryAppointment;
import be.kdg.prog6.landside.ports.in.MakeAppointmentUseCase;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;


@Service
public class MakeAppointmentImpl implements MakeAppointmentUseCase {


    @Override
    public DeliveryAppointment createAppointment(LocalDateTime dateTime) {

        DeliveryAppointment appointment = new DeliveryAppointment(null, null, null, dateTime);
        return appointment;
    }
}
