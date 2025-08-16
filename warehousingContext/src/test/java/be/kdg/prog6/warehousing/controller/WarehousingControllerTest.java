package be.kdg.prog6.warehousing.controller;
import be.kdg.prog6.warehousing.adapters.in.WarehousingController;
import be.kdg.prog6.warehousing.domain.Warehouse;
import be.kdg.prog6.warehousing.domain.Seller;
import be.kdg.prog6.warehousing.domain.WarehouseAction;
import be.kdg.prog6.warehousing.domain.WarehouseActivity;
import be.kdg.prog6.warehousing.events.commands.IncomingShipmentCommand;
import be.kdg.prog6.warehousing.ports.in.ReceiveShipmentUseCase;
import be.kdg.prog6.warehousing.ports.in.WarehouseCurrentCapacityUseCase;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

import static org.hamcrest.Matchers.is;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(WarehousingController.class)
public class WarehousingControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ReceiveShipmentUseCase receiveShipmentUseCase;

    @MockBean
    private WarehouseCurrentCapacityUseCase warehouseCurrentCapacityUseCase;

    @Test
    void testCheckCapacity() throws Exception {
        UUID warehouseId = UUID.randomUUID();
        UUID sellerId = UUID.randomUUID();

        Warehouse warehouse = Mockito.mock(Warehouse.class);
        when(warehouse.getWarehouseId()).thenReturn(new Warehouse.WarehouseUUID(warehouseId));
        when(receiveShipmentUseCase.searchWarehouse(any(Seller.SellerUUID.class), any(String.class)))
                .thenReturn(Optional.of(warehouse));
        when(warehouseCurrentCapacityUseCase.getCurrentCapacityPercentage(any(Warehouse.WarehouseUUID.class)))
                .thenReturn(0.5);

        mockMvc.perform(get("/warehousing/check-capacity")
                        .param("sellerId", sellerId.toString())
                        .param("material", "Iron"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.['" + warehouseId + "']", is(true)));
    }

    @Test
    void testReceiveShipment() throws Exception {
        UUID warehouseId = UUID.randomUUID();

        mockMvc.perform(post("/warehousing/receiveShipment/{id}", warehouseId)
                        .param("amount", "100"))
                .andExpect(status().isOk());

        // Verify the use case was called
        ArgumentCaptor<IncomingShipmentCommand> captor = ArgumentCaptor.forClass(IncomingShipmentCommand.class);
        verify(receiveShipmentUseCase).receiveShipment(captor.capture());

        assert captor.getValue().amount() == 100;
        assert captor.getValue().warehouse().uuid().equals(warehouseId);
    }

    @Test
    void testCurrentStock() throws Exception {
        UUID warehouseId = UUID.randomUUID();
        when(warehouseCurrentCapacityUseCase.getCurrentCapacity(any(Warehouse.WarehouseUUID.class)))
                .thenReturn(500);

        mockMvc.perform(get("/warehousing/currentStock")
                        .param("uuid", warehouseId.toString()))
                .andExpect(status().isOk())
                .andExpect(content().string("Current stock: 500 KT"));
    }

    @Test
    void testActivities() throws Exception {
        UUID warehouseId = UUID.randomUUID();// create mock activities
        WarehouseActivity activity1 = new WarehouseActivity(WarehouseAction.SAVED, 100.0, LocalDateTime.now().minusDays(1));
        WarehouseActivity activity2 = new WarehouseActivity(WarehouseAction.SOLD, 50.0, LocalDateTime.now());

// mock the method
        when(warehouseCurrentCapacityUseCase.getCapacityHistory(any(Warehouse.WarehouseUUID.class)))
                .thenReturn(List.of(activity1, activity2));

        mockMvc.perform(get("/warehousing/activities")
                        .param("uuid", warehouseId.toString()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].action").value("SAVED"))
                .andExpect(jsonPath("$[0].amount").value(100.0))
                .andExpect(jsonPath("$[1].action").value("SOLD"))
                .andExpect(jsonPath("$[1].amount").value(50.0));
    }
}
