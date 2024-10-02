package be.kdg.prog6.landside.core;

import be.kdg.prog6.landside.domain.DeliveryAppointment;
import be.kdg.prog6.landside.domain.Truck;
import be.kdg.prog6.landside.ports.in.GateUseCase;
import be.kdg.prog6.landside.ports.out.AppointmentPort;
import be.kdg.prog6.landside.ports.out.TruckPort;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.time.LocalDateTime;

@Service
public class GateFunctionsImpl implements GateUseCase {
    private TruckPort truckPort;
    private AppointmentPort appointmentPort;

    public GateFunctionsImpl(TruckPort truckPort, AppointmentPort appointmentPort) {
        this.truckPort = truckPort;
        this.appointmentPort = appointmentPort;
    }

    @Override
    public boolean isAllowedToEnter(String licensePlate, LocalDateTime dateTime) {
        Truck truck = truckPort.getTruck(licensePlate);
        DeliveryAppointment appointment = appointmentPort.getAppointment(licensePlate);
        return isWithinSameHour(appointment.getAppointmentTime(), dateTime);
    }

    private static boolean isWithinSameHour(LocalDateTime firstDateTime, LocalDateTime secondDateTime) {
        return firstDateTime.getYear() == secondDateTime.getYear() &&
                firstDateTime.getMonth() == secondDateTime.getMonth() &&
                firstDateTime.getDayOfMonth() == secondDateTime.getDayOfMonth() &&
                firstDateTime.getHour() == secondDateTime.getHour();
    }
}
