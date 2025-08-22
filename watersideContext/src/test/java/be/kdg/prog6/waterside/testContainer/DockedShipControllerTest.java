package be.kdg.prog6.waterside.testContainer;

import be.kdg.prog6.waterside.WatersideApplication;
import be.kdg.prog6.waterside.adapters.in.dto.ShipArrivalDto;
import be.kdg.prog6.waterside.adapters.out.entity.PurchaseOrderJPAEntity;
import be.kdg.prog6.waterside.adapters.out.entity.ShippingOrderJPAEntity;
import be.kdg.prog6.waterside.adapters.out.repository.PurchaseOrderRepo;
import be.kdg.prog6.waterside.adapters.out.repository.ShippingOrderRepo;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Profile;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@AutoConfigureMockMvc
@SpringBootTest(classes = WatersideApplication.class)
@Profile("test")
public class DockedShipControllerTest extends AbstractDatabaseTest{
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private PurchaseOrderRepo purchaseOrderRepo;

    @Autowired
    private ShippingOrderRepo shippingOrderRepo;

    @Test
    void shouldCreateShippingOrderWhenShipArrives() throws Exception {
        // ✅ Arrange: Insert PurchaseOrder into DB
        UUID purchaseOrderId = UUID.randomUUID();
        PurchaseOrderJPAEntity poEntity = new PurchaseOrderJPAEntity();
        poEntity.setId(purchaseOrderId);
        poEntity.setPickUpDateTime(LocalDateTime.now());
        purchaseOrderRepo.save(poEntity);

        // ✅ Prepare request
        ShipArrivalDto dto = new ShipArrivalDto(
                UUID.randomUUID().toString(),  // vesselId
                purchaseOrderId.toString()     // purchaseOrderId
        );

        // ✅ Act: POST to controller
        final ResultActions response = mockMvc.perform(post("/dockedShip", dto));

        // ✅ Assert response
//        assertEquals(HttpStatus.CREATED, response.getStatusCode());
//        assertTrue(response.getBody().contains("Ship arrival saved successfully"));
            response.andExpect(status().isCreated());

        // ✅ Assert ShippingOrder was persisted
        List<ShippingOrderJPAEntity> allOrders = shippingOrderRepo.findAll();
        assertEquals(1, allOrders.size());
        assertEquals(purchaseOrderId, allOrders.get(0).getPurchaseOrder().getId());
    }
}
