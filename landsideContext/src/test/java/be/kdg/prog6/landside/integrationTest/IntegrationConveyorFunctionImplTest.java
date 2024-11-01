//package be.kdg.prog6.landside.integrationTest;
//
//import be.kdg.prog6.landside.core.ConveyorFunctionImpl;
//import be.kdg.prog6.landside.ports.out.AppointmentPort;
//import be.kdg.prog6.landside.ports.out.ConveyorPort;
//import be.kdg.prog6.landside.ports.out.DeliveryEventPort;
//import be.kdg.prog6.landside.ports.out.TruckPort;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.extension.ExtendWith;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.test.context.junit.jupiter.SpringExtension;
//import be.kdg.prog6.landside.adapters.out.messaging.eventEntity.DeliveryEvent;
//import be.kdg.prog6.landside.domain.DeliveryAppointment;
//import be.kdg.prog6.landside.domain.PayloadDeliveryTicket;
//import be.kdg.prog6.landside.domain.Truck;
//import org.springframework.boot.test.mock.mockito.MockBean;
//
//import java.time.LocalDateTime;
//import java.util.UUID;
//
//import static org.junit.jupiter.api.Assertions.assertFalse;
//import static org.junit.jupiter.api.Assertions.assertTrue;
//import static org.mockito.Mockito.*;
//
//@ExtendWith(SpringExtension.class)
//public class IntegrationConveyorFunctionImplTest {
//
//    @Autowired
//    private ConveyorFunctionImpl conveyorFunction;
//
//    @MockBean
//    private AppointmentPort appointmentPort;
//    @MockBean
//    private TruckPort truckPort;
//    @MockBean
//    private ConveyorPort conveyorPort;
//    @MockBean
//    private DeliveryEventPort deliveryEventPort;
//
//    private static final String LICENSE_PLATE = "ABC123";
//
//
//    @Test
//    void testDropOffGoods_withValidTruckAndAppointment() {
//        // Arrange
//        Truck truck = new Truck(LICENSE_PLATE);
//        DeliveryAppointment appointment = new DeliveryAppointment(truck, LocalDateTime.now());
//        appointment.setMaterialToBeDelivered("Material A");
//        appointment.setDesignatedWarehouse(UUID.randomUUID());
//        appointment.setAmountToBeDelivered(100);
//
//        // Mocking the behavior of the dependencies
//        when(truckPort.getTruck(LICENSE_PLATE)).thenReturn(truck);
//        when(appointmentPort.getAppointment(truck)).thenReturn(appointment);
//        when(conveyorPort.savePDT(any(PayloadDeliveryTicket.class)));
//        when(deliveryEventPort.publishDelivery(any(DeliveryEvent.class))).thenReturn(true);
//
//        // Act
//        conveyorFunction.dropOffGoods(LICENSE_PLATE);
//
//        // Assert
//        verify(conveyorPort, times(1)).savePDT(any(PayloadDeliveryTicket.class));
//        verify(deliveryEventPort, times(1)).publishDelivery(any(DeliveryEvent.class));
//    }
//
//    @Test
//    void testDropOffGoods_withNonExistentTruck() {
//        // Arrange
//        when(truckPort.getTruck(LICENSE_PLATE)).thenReturn(null);
//
//        // Act
//        boolean result = conveyorFunction.dropOffGoods(LICENSE_PLATE);
//
//        // Assert
//        assertFalse(result);
//        verify(conveyorPort, never()).savePDT(any(PayloadDeliveryTicket.class));
//        verify(deliveryEventPort, never()).publishDelivery(any(DeliveryEvent.class));
//    }
//}
