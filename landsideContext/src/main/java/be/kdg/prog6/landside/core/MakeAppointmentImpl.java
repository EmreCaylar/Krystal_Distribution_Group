package be.kdg.prog6.landside.core;

import be.kdg.prog6.landside.domain.DeliveryAppointment;
import be.kdg.prog6.landside.domain.Truck;
import be.kdg.prog6.landside.ports.in.MakeAppointmentUseCase;
import be.kdg.prog6.landside.ports.in.MaterialUseCase;
import be.kdg.prog6.landside.ports.out.AppointmentPort;
import be.kdg.prog6.landside.ports.out.MaterialPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;


@Service
public class MakeAppointmentImpl implements MakeAppointmentUseCase, MaterialUseCase {


    private static final Logger log = LoggerFactory.getLogger(MakeAppointmentImpl.class);
    private final AppointmentPort saveMadeAppointment;
    private final MaterialPort materialPort;

    public MakeAppointmentImpl(AppointmentPort saveMadeAppointment, MaterialPort materialPort) {
        this.saveMadeAppointment = saveMadeAppointment;
        this.materialPort = materialPort;
    }

    @Override
    public DeliveryAppointment createAppointment(LocalDateTime dateTime, Truck truck, int amount, String material, UUID uuid) {
        log.error("uuid: {}", uuid);
        DeliveryAppointment appointment = new DeliveryAppointment( truck, dateTime, amount, material, uuid);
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
