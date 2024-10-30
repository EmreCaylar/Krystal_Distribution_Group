package be.kdg.prog6.landside.core;

import be.kdg.prog6.landside.domain.DeliveryAppointment;
import be.kdg.prog6.landside.ports.in.GateUseCase;
import be.kdg.prog6.landside.ports.out.AppointmentLoadAtHourPort;
import be.kdg.prog6.landside.ports.out.AppointmentPort;
import be.kdg.prog6.landside.ports.out.UpdateAppointmentPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class GateFunctionsImpl implements GateUseCase {
    private static final Logger log = LoggerFactory.getLogger(GateFunctionsImpl.class);
    private UpdateAppointmentPort updateAppointmentPort;
    private AppointmentLoadAtHourPort appointmentLoadAtHourPort;

    public GateFunctionsImpl(UpdateAppointmentPort updateAppointmentPort, AppointmentLoadAtHourPort appointmentLoadAtHourPort) {
        this.updateAppointmentPort = updateAppointmentPort;
        this.appointmentLoadAtHourPort = appointmentLoadAtHourPort;
    }

    @Override
    public DeliveryAppointment truckArrival(String licensePlate, LocalDateTime dateTime) {
        try {
            List<DeliveryAppointment> appointments = appointmentLoadAtHourPort.getAppointmentsAtHour(dateTime);
            if (appointments.isEmpty()) {
                return null;
            }
            for (DeliveryAppointment appointment : appointments) {
                if (appointment.isAllowedToEnter(licensePlate)) {
                    appointment.recordArrival(LocalDateTime.now());
                    updateAppointmentPort.updateAppointment(appointment);
                    return appointment;
                }
            }
            return null;

        } catch (Exception e) {
            throw new RuntimeException("Error during truck arrival check", e);
        }
    }
}
