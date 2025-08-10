//package be.kdg.prog6.landside.container;
//
//import be.kdg.prog6.landside.core.ConveyorFunctionImpl;
//import be.kdg.prog6.landside.domain.DeliveryAppointment;
//import be.kdg.prog6.landside.domain.Truck;
//import be.kdg.prog6.landside.ports.out.*;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.mockito.MockitoAnnotations;
//import org.springframework.amqp.rabbit.core.RabbitTemplate;
//
//import java.util.UUID;
//
//import static org.junit.jupiter.api.Assertions.assertFalse;
//import static org.junit.jupiter.api.Assertions.assertTrue;
//import static org.mockito.ArgumentMatchers.any;
//import static org.mockito.ArgumentMatchers.anyString;
//import static org.mockito.Mockito.*;
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
//import static org.mockito.ArgumentMatchers.any;
//
//import be.kdg.prog6.landside.ports.out.AppointmentPort;
//import be.kdg.prog6.landside.ports.out.ConveyorPort;
//
//import java.time.LocalDateTime;
//
//public class LandsideControllerTest extends ContainersTest{
//    @Mock
//    private AppointmentPort appointmentPort;
//
//    @Mock
//    private DeliveryEventPort deliveryEvent;
//
//    @Mock
//    private TruckPort truckPort;
//
//    @Mock
//    private ConveyorPort conveyorPort;
//
//    @Mock
//    private RabbitTemplate rabbitTemplate;
//
//    @InjectMocks
//    private ConveyorFunctionImpl conveyorFunction; // Replace with your actual service class
//
//    @BeforeEach
//    void setUp() {
//        MockitoAnnotations.openMocks(this);
//    }
//
//    @Test
//    void testDropOffGoods_withValidAppointment() {
//        // Arrange
//        String licensePlate = "ABC123";
//        Truck truck = new Truck(licensePlate);
//        DeliveryAppointment appointment = new DeliveryAppointment(truck, LocalDateTime.now()); // create a valid appointment object
//        appointment.setMaterialToBeDelivered("Material");
//        appointment.setDesignatedWarehouse(UUID.randomUUID());
//
//        when(truckPort.findByLicensePlateAndInProgress(eq(licensePlate))).thenReturn(truck);
//        when(appointmentPort.getAppointment(truck)).thenReturn(appointment);
//
//        when(rabbitTemplate.convertSendAndReceive(anyString(), anyString(), anyString())).thenReturn(true); // Mock response
//
//        // Act
//        conveyorFunction.dropOffGoods(licensePlate);
//
//        // Assert
//        verify(conveyorPort, times(1)).savePDT(any()); // Verify interactions
//        verify(deliveryEvent, times(1)).publishDelivery(any());
//    }
//
//    @Test
//    void testDropOffGoods_withNoAppointment() {
//        // Arrange
//        String licensePlate = "XYZ789";
//
//        when(appointmentPort.getAppointment(any())).thenReturn(null); // Simulate no appointment
//
//        // Act
//        conveyorFunction.dropOffGoods(licensePlate);
//
//        // Assert
//        verify(conveyorPort, never()).savePDT(any()); // Ensure no save action is performed
//        verify(deliveryEvent, never()).publishDelivery(any());
//    }
//}
