//import be.kdg.prog6.landside.LandsideApplication;
//import be.kdg.prog6.landside.adapters.out.persistance.AppointmentDTO;
//import be.kdg.prog6.landside.domain.Truck;
//import be.kdg.prog6.landside.ports.in.MakeAppointmentUseCase;
//import com.fasterxml.jackson.databind.ObjectMapper;
//import org.junit.jupiter.api.Test;
//import org.mockito.Mockito;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.boot.test.mock.mockito.MockBean;
//import org.springframework.http.MediaType;
//import org.springframework.test.web.servlet.MockMvc;
//import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
//
//import java.time.LocalDateTime;
//import java.util.UUID;
//
//import static org.mockito.ArgumentMatchers.any;
//import static org.mockito.ArgumentMatchers.anyInt;
//import static org.mockito.Mockito.never;
//import static org.mockito.Mockito.times;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
//
//@SpringBootTest(classes = LandsideApplication.class)
//@AutoConfigureMockMvc
//public class AppointmentControllerIntegrationTest {
//
//    @Autowired
//    private MockMvc mockMvc;
//
//
//    @MockBean
//    private MakeAppointmentUseCase makeAppointmentUseCase;
//
//    @Test
//    public void testCreateAppointmentSuccess() throws Exception {
//        // Arrange
//        String licensePlate = "ABC123";
//        String material = "Steel";
//        int amount = 5;
//        LocalDateTime date = LocalDateTime.of(2024, 10, 7, 10, 0);
//        LocalDateTime roundedTime = roundToNearestHour(date);
//
//        Truck mockTruck = new Truck(licensePlate);
//
//        // Stubbing use case calls
//        Mockito.when(makeAppointmentUseCase.amountOfAppointments(roundedTime)).thenReturn(true);
//
//        // Act & Assert
////        mockMvc.perform(MockMvcRequestBuilders.post("/appointment/date/{date}/license/{licensePlate}/type/{material}/amount/{amount}", date, licensePlate, material, amount))
////                .andExpect(status().isOk());
//
//        AppointmentDTO appointment = new AppointmentDTO("sellerId", any(), mockTruck.getLicensePlate(), material, amount, 0.1f, 0.02f);
//
//        mockMvc.perform(MockMvcRequestBuilders.post("http://localhost:8090/api/landside/appointment")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content(new ObjectMapper().writeValueAsString(appointment)))
//                .andExpect(status().isOk());
//
//        // Verify that the appointment creation use case was called
//        Mockito.verify(makeAppointmentUseCase, times(1)).createAppointment(appointment);
//    }
//
////    @Test
////    public void testCreateAppointmentMaxAppointmentsReached() throws Exception {
////        // Arrange
////        String licensePlate = "XYZ789";
////        String material = "Aluminum";
////        int amount = 10;
////        LocalDateTime date = LocalDateTime.of(2024, 10, 7, 11, 0);
////        LocalDateTime roundedTime = roundToNearestHour(date);
////
////        Truck mockTruck = new Truck(licensePlate);
////
////        // Stubbing use case calls
////        Mockito.when(makeTruckUseCase.createTruck(licensePlate)).thenReturn(mockTruck);
////        Mockito.when(makeAppointmentUseCase.amountOfAppointments(roundedTime)).thenReturn(false);  // Max reached
////
////        // Act & Assert
////        mockMvc.perform(MockMvcRequestBuilders.post("/appointment/date/{date}/license/{licensePlate}/type/{material}/amount/{amount}", date, licensePlate, material, amount))
////                .andExpect(status().isOk());
////
////        // Verify that the appointment creation use case was NOT called due to max appointments
////        Mockito.verify(makeAppointmentUseCase, never()).createAppointment(any());
////    }
//
//    // Helper method to round to the nearest hour
//    private LocalDateTime roundToNearestHour(LocalDateTime date) {
//        return date.withMinute(0).withSecond(0).withNano(0);
//    }
//}
