package be.kdg.prog6.landside.ports.in;

import be.kdg.prog6.landside.domain.DeliveryAppointment;

import java.time.LocalDate;
import java.util.List;

public interface GetAppointmentsUseCase {
    List<DeliveryAppointment> fetchAppointmentsOnDate(LocalDate date);
    int fetchCountOfPresentTrucks(LocalDate date);
}
