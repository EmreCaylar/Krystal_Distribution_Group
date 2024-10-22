package be.kdg.prog6.landside.core;

import be.kdg.prog6.landside.domain.DeliveryAppointment;
import be.kdg.prog6.landside.domain.Truck;
import be.kdg.prog6.landside.ports.in.GateUseCase;
import be.kdg.prog6.landside.ports.out.AppointmentPort;
import be.kdg.prog6.landside.ports.out.TruckPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class GateFunctionsImpl implements GateUseCase {
    private static final Logger log = LoggerFactory.getLogger(GateFunctionsImpl.class);
    private TruckPort truckPort;
    private AppointmentPort appointmentPort;

    public GateFunctionsImpl(TruckPort truckPort, AppointmentPort appointmentPort) {
        this.truckPort = truckPort;
        this.appointmentPort = appointmentPort;
    }

    @Override
    public boolean isAllowedToEnter(String licensePlate, LocalDateTime dateTime) {
        Truck truck = truckPort.getTruck(licensePlate);
        DeliveryAppointment appointment = appointmentPort.getAppointment(truck);
        return isWithinSameHour(appointment.getAppointmentTime(), dateTime);
    }

    @Override
    public DeliveryAppointment truckArrival(String licensePlate, LocalDateTime dateTime) {
        try {
            List<DeliveryAppointment> appointments = appointmentPort.getAppointmentsAtHour(dateTime);
            if (appointments.isEmpty()) {
                return null;
            }
            for (DeliveryAppointment appointment : appointments) {
                if (appointment.isAllowedToEnter(licensePlate)) {
                    appointment.recordArrival(LocalDateTime.now());
                    log.error("updating appointment: {}", appointment);
                    appointmentPort.SaveAppointment(appointment);
                    return appointment;
                }
            }
            return null;

        } catch (Exception e) {
            throw new RuntimeException("Error during truck arrival check", e);
        }
    }


    private static boolean isWithinSameHour(LocalDateTime firstDateTime, LocalDateTime secondDateTime) {
        return firstDateTime.getYear() == secondDateTime.getYear() &&
                firstDateTime.getMonth() == secondDateTime.getMonth() &&
                firstDateTime.getDayOfMonth() == secondDateTime.getDayOfMonth() &&
                firstDateTime.getHour() == secondDateTime.getHour();
    }
}
