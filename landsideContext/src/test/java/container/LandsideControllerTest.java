package container;

import be.kdg.prog6.common.events.EventMessage;
import be.kdg.prog6.landside.adapters.out.messaging.DeliveryAMQPPublisher;
import be.kdg.prog6.landside.core.ConveyorFunctionImpl;
import be.kdg.prog6.landside.domain.DeliveryAppointment;
import be.kdg.prog6.landside.domain.Truck;
import be.kdg.prog6.landside.ports.out.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.rabbit.listener.SimpleMessageListenerContainer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;
import org.testcontainers.containers.RabbitMQContainer;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;
import static org.springframework.http.MediaType.APPLICATION_JSON;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import be.kdg.prog6.landside.domain.DeliveryAppointment;
import be.kdg.prog6.landside.ports.out.AppointmentPort;
import be.kdg.prog6.landside.ports.out.ConveyorPort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.amqp.rabbit.core.RabbitTemplate;

import java.time.LocalDateTime;
import java.util.UUID;
public class LandsideControllerTest extends ContainersTest{
    @Mock
    private AppointmentPort appointmentPort;
    @Mock
    private SaveLoadedTruck saveLoadedTruck;

    @Mock
    private DeliveryEventPort deliveryEvent;

    @Mock
    private TruckPort truckPort;

    @Mock
    private ConveyorPort conveyorPort;

    @Mock
    private RabbitTemplate rabbitTemplate;

    @InjectMocks
    private ConveyorFunctionImpl conveyorFunction; // Replace with your actual service class

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testDropOffGoods_withValidAppointment() {
        // Arrange
        String licensePlate = "ABC123";
        Truck truck = new Truck(licensePlate);
//        saveLoadedTruck.SaveTruck(truck);
        DeliveryAppointment appointment = new DeliveryAppointment(truck, LocalDateTime.now()); // create a valid appointment object
        appointment.setMaterialToBeDelivered("Material");
        appointment.setDesignatedWarehouse(UUID.randomUUID());

        when(appointmentPort.getAppointment(truck)).thenReturn(appointment);
        when(truckPort.getTruck(eq(licensePlate))).thenReturn(truck);

        when(rabbitTemplate.convertSendAndReceive(anyString(), anyString(), anyString())).thenReturn(true); // Mock response

        // Act
        conveyorFunction.dropOffGoods(licensePlate);

        // Assert
        verify(conveyorPort, times(1)).savePDT(any()); // Verify interactions
        verify(deliveryEvent, times(1)).publishDelivery(any());
    }

    @Test
    void testDropOffGoods_withNoAppointment() {
        // Arrange
        String licensePlate = "XYZ789";

        when(appointmentPort.getAppointment(any())).thenReturn(null); // Simulate no appointment

        // Act
        boolean result = conveyorFunction.dropOffGoods(licensePlate);

        // Assert
        assertFalse(result); // Validate the outcome for no appointment
        verify(conveyorPort, never()).savePDT(any()); // Ensure no save action is performed
        verify(rabbitTemplate, never()).convertSendAndReceive(anyString(), anyString(), anyString());
    }
}
