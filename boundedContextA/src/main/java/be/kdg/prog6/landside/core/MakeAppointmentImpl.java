package be.kdg.prog6.landside.core;

import be.kdg.prog6.landside.domain.DeliveryAppointment;
import be.kdg.prog6.landside.domain.Truck;
import be.kdg.prog6.landside.ports.in.MakeAppointmentUseCase;
import be.kdg.prog6.landside.ports.in.MaterialUseCase;
import be.kdg.prog6.landside.ports.out.AppointmentPort;
import be.kdg.prog6.landside.ports.out.MaterialPort;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;


@Service
public class MakeAppointmentImpl implements MakeAppointmentUseCase, MaterialUseCase {


    private final AppointmentPort saveMadeAppointment;
    private final MaterialPort materialPort;

    public MakeAppointmentImpl(AppointmentPort saveMadeAppointment, MaterialPort materialPort) {
        this.saveMadeAppointment = saveMadeAppointment;
        this.materialPort = materialPort;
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

    @Override
    public String getMaterial(String name) {
        return materialPort.getMaterialByName(name).getName();
    }
}
