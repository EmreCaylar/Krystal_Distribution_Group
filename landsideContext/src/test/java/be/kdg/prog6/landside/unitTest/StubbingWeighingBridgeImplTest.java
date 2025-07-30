package be.kdg.prog6.landside.unitTest;


import be.kdg.prog6.landside.core.WeighingBridgeImpl;
import be.kdg.prog6.landside.domain.DeliveryAppointment;
import be.kdg.prog6.landside.domain.PayloadDeliveryTicket;
import be.kdg.prog6.landside.domain.Truck;
import be.kdg.prog6.landside.ports.out.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class StubbingWeighingBridgeImplTest {

    @Mock
    private AppointmentPort appointmentPort;
    @Mock
    private TruckPort truckPort;
    @Mock
    private LoadPDTPort loadPDTPort;
    @Mock
    private UpdatePDTPort updatePDTPort;

    @Mock
    private SaveLoadedTruck saveLoadedTruck;

    @Mock
    private UpdateAppointmentPort updateAppointmentPort;

    @InjectMocks
    private WeighingBridgeImpl weighingBridge;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testWeightIn_Success() {
        String licensePlate = "ABC123";
        float weight = 1000f;
        Truck mockTruck = mock(Truck.class);
        DeliveryAppointment mockAppointment = mock(DeliveryAppointment.class);

        when(truckPort.findByLicensePlateAndInProgress(licensePlate)).thenReturn(mockTruck);
        when(appointmentPort.getAppointment(mockTruck)).thenReturn(mockAppointment);
        when(mockAppointment.weightChecksOnIn()).thenReturn(true);

        boolean result = weighingBridge.weightIn(licensePlate, weight);

        assertTrue(result);
        verify(mockAppointment).setWeight(weight);
        verify(updateAppointmentPort).updateAppointment(mockAppointment);
    }

    @Test
    void testWeightIn_Failure() {
        String licensePlate = "ABC123";
        float weight = 1000f;
        Truck mockTruck = mock(Truck.class);
        DeliveryAppointment mockAppointment = mock(DeliveryAppointment.class);

        when(truckPort.findByLicensePlateAndInProgress(licensePlate)).thenReturn(mockTruck);
        when(appointmentPort.getAppointment(mockTruck)).thenReturn(mockAppointment);
        when(mockAppointment.weightChecksOnIn()).thenReturn(false);

        boolean result = weighingBridge.weightIn(licensePlate, weight);

        assertFalse(result);
        verify(mockAppointment).setWeight(weight);
        verify(updateAppointmentPort).updateAppointment(mockAppointment);
    }

    @Test
    void testWeighOut() {
        String licensePlate = "DEF456";
        float weight = 900f;
        Truck mockTruck = mock(Truck.class);
        DeliveryAppointment mockAppointment = mock(DeliveryAppointment.class);
        PayloadDeliveryTicket pdt = mock(PayloadDeliveryTicket.class);

        when(loadPDTPort.loadPDT(any(UUID.class))).thenReturn(pdt);
        when(pdt.getPDTId()).thenReturn(UUID.randomUUID());
        when(pdt.getAmount()).thenReturn(300f); // Mock the amount to be delivered
        when(truckPort.findByLicensePlateAndInProgress(licensePlate)).thenReturn(mockTruck);
        when(appointmentPort.getAppointment(mockTruck)).thenReturn(mockAppointment);
        when(mockAppointment.weightChecksOnOut()).thenReturn(true);
        when(mockAppointment.getTruckWeightOnArrival()).thenReturn(1200f);
        boolean result = weighingBridge.weighOut(pdt.getPDTId(), licensePlate, weight);

        assertTrue(result);
        verify(mockAppointment).setTruckWeightOnDeparture(weight);
        verify(mockAppointment).setCompleted(true);
        verify(mockAppointment).setOnSite(false);
        verify(mockAppointment).setDepartureTime(any(LocalDateTime.class));
        verify(mockAppointment).setNetWeightDelivered(300f);
        verify(updateAppointmentPort).updateAppointment(mockAppointment);
    }

    @Test
    void testGetWarehouse() {
        String licensePlate = "GHI789";
        UUID warehouseId = UUID.randomUUID();
        Truck mockTruck = mock(Truck.class);
        DeliveryAppointment mockAppointment = mock(DeliveryAppointment.class);

        when(truckPort.findByLicensePlateAndInProgress(licensePlate)).thenReturn(mockTruck);
        when(appointmentPort.getAppointment(mockTruck)).thenReturn(mockAppointment);
        when(mockAppointment.getDesignatedWarehouse()).thenReturn(warehouseId);

        UUID result = weighingBridge.getWarehouse(licensePlate);

        verify(appointmentPort).getAppointment(mockTruck);
        assertEquals(result, warehouseId);
    }
}
