package be.kdg.prog6.landside.core;

import be.kdg.prog6.landside.domain.DeliveryAppointment;
import be.kdg.prog6.landside.ports.in.GetAppointmentsUseCase;
import be.kdg.prog6.landside.ports.out.AppointmentPort;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class GetAppointmentsImpl implements GetAppointmentsUseCase {
    private final AppointmentPort appointmentPort;

    public GetAppointmentsImpl(AppointmentPort appointmentPort) {
        this.appointmentPort = appointmentPort;
    }

    @Override
    public List<DeliveryAppointment> fetchAppointmentsOnDate(LocalDate date) {
        return appointmentPort.fetchAppointmentOnDate(date);
    }

    @Override
    public int fetchCountOfPresentTrucks(LocalDate date) {
        return appointmentPort.fetchAppointmentsInProgress(date).size();
    }

}
