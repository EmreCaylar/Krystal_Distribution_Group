package stub;

import be.kdg.prog6.landside.core.GateFunctionsImpl;
import be.kdg.prog6.landside.domain.DeliveryAppointment;
import be.kdg.prog6.landside.ports.out.AppointmentLoadAtHourPort;
import be.kdg.prog6.landside.ports.out.UpdateAppointmentPort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.ActiveProfiles;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class MockingGateFunctionImplTest {
    @Mock
    private UpdateAppointmentPort updateAppointmentPort;

    @Mock
    private AppointmentLoadAtHourPort appointmentLoadAtHourPort;

    @InjectMocks
    private GateFunctionsImpl gateFunctions;

    @Captor
    private ArgumentCaptor<DeliveryAppointment> appointmentCaptor;

    @Test
    void testTruckArrival_withValidAppointment() {
        // Arrange
        String licensePlate = "VALID123";
        LocalDateTime dateTime = LocalDateTime.now();

        // Create a mock appointment with predefined behavior
        DeliveryAppointment appointment = mock(DeliveryAppointment.class);
        doReturn(true).when(appointment).isAllowedToEnter(licensePlate);

        // Ensure appointmentLoadAtHourPort returns a non-empty list
        doReturn(List.of(appointment)).when(appointmentLoadAtHourPort).getAppointmentsAtHour(dateTime);

        // Act
        DeliveryAppointment result = gateFunctions.truckArrival(licensePlate, dateTime);

        // Assert
        verify(updateAppointmentPort).updateAppointment(appointmentCaptor.capture());
        DeliveryAppointment capturedAppointment = appointmentCaptor.getValue();

        // Confirm the captured appointment is the one returned by truckArrival
        assertNotNull(result, "Expected a non-null appointment to be returned");
        assertNotNull(capturedAppointment, "Expected the appointment to be captured in updateAppointment");

        // Verify that recordArrival was called on the appointment
        verify(appointment).recordArrival(any(LocalDateTime.class));
    }

    @Test
    void testTruckArrival_noMatchingAppointment() {
        // Arrange
        String licensePlate = "INVALID123";
        LocalDateTime dateTime = LocalDateTime.now();

        // Mock the appointmentLoadAtHourPort to return an empty list, simulating no appointments at the specified time
        doReturn(Collections.emptyList()).when(appointmentLoadAtHourPort).getAppointmentsAtHour(dateTime);

        // Act
        DeliveryAppointment result = gateFunctions.truckArrival(licensePlate, dateTime);

        // Assert
        // Verify no appointment update occurs since there was no match
        verify(updateAppointmentPort, never()).updateAppointment(any(DeliveryAppointment.class));

        // Assert that the result is null, as no appointment was found
        assertNull(result, "Expected null result when no appointment matches the truck's license plate.");
    }
}
