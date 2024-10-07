package be.kdg.prog6.landside.core;

import be.kdg.prog6.landside.domain.DeliveryAppointment;
import be.kdg.prog6.landside.domain.Truck;
import be.kdg.prog6.landside.ports.in.MakeAppointmentUseCase;
import be.kdg.prog6.landside.ports.out.AppointmentPort;
import be.kdg.prog6.landside.ports.out.AppointmentPortF;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;


@Service
public class MakeAppointmentImpl implements MakeAppointmentUseCase {


    private final AppointmentPort saveMadeAppointment;

    public MakeAppointmentImpl(AppointmentPort saveMadeAppointment) {
        this.saveMadeAppointment = saveMadeAppointment;
    }

    @Override
    public DeliveryAppointment createAppointment(LocalDateTime dateTime, Truck truck, int amount, String material) {
        DeliveryAppointment appointment = new DeliveryAppointment( truck, dateTime, amount, material);
        saveMadeAppointment.SaveAppointment(appointment);
        return appointment;
    }

    @Override
    public boolean amountOfAppointments(LocalDateTime dateTime) {
        return saveMadeAppointment.getAppointmentsAtHour(dateTime).size() < 40;
    }
}
