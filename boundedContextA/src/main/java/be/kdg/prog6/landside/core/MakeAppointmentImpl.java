package be.kdg.prog6.landside.core;

import be.kdg.prog6.landside.domain.DeliveryAppointment;
import be.kdg.prog6.landside.domain.Truck;
import be.kdg.prog6.landside.ports.in.MakeAppointmentUseCase;
import be.kdg.prog6.landside.ports.out.SaveMadeAppointment;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;


@Service
public class MakeAppointmentImpl implements MakeAppointmentUseCase {

    private final SaveMadeAppointment saveMadeAppointment;

    public MakeAppointmentImpl(SaveMadeAppointment saveMadeAppointment) {
        this.saveMadeAppointment = saveMadeAppointment;
    }

    @Override
    public DeliveryAppointment createAppointment(LocalDateTime dateTime, Truck truck) {

        DeliveryAppointment appointment = new DeliveryAppointment( truck, null, dateTime);
        saveMadeAppointment.SaveAppointment(appointment);
        return appointment;
    }
}
