package be.kdg.prog6.landside.ports.out;

import be.kdg.prog6.landside.domain.DeliveryAppointment;

import java.time.LocalDateTime;
import java.util.List;

public interface AppointmentLoadAtHourPort {

    List<DeliveryAppointment> getAppointmentsAtHour(LocalDateTime localDateTime);

}
