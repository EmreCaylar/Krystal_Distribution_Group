//package be.kdg.prog6.waterside.testContainer;
//
//import be.kdg.prog6.waterside.adapters.out.WatersideDBAdapter;
//import be.kdg.prog6.waterside.adapters.out.repository.PurchaseOrderRepo;
//import be.kdg.prog6.waterside.domain.EnterpriseNumber;
//import be.kdg.prog6.waterside.domain.MaterialLine;
//import be.kdg.prog6.waterside.domain.PurchaseOrder;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.context.SpringBootTest;
//
//import java.time.LocalDate;
//import java.time.LocalDateTime;
//import java.time.LocalTime;
//import java.util.List;
//import java.util.UUID;
//
//import static org.assertj.core.api.Assertions.assertThat;
//@SpringBootTest
//public class WatersideDBAdapterTest extends ContainersTest {
//
//
//    @Autowired
//    private WatersideDBAdapter adapter;
//
//    @Autowired
//    private PurchaseOrderRepo purchaseOrderRepo;
//    @Test
//    void shouldSaveAndLoadPurchaseOrder() {
//        UUID id = UUID.randomUUID();
//        // given
//        UUID poId = UUID.randomUUID();
//        EnterpriseNumber buyer = new EnterpriseNumber(id);
//        List<MaterialLine> materials = List.of(
//                new MaterialLine("Steel", 100, 5f),
//                new MaterialLine("Plastic", 50, 3f)
//        );
//
//        PurchaseOrder po = new PurchaseOrder(poId, buyer, materials);
//        po.setPickUpDateTime(LocalDateTime.now().plusDays(1));
//        po.setSellerId(UUID.randomUUID());
//
//        // when
//        adapter.savePurchaseOrder(po);
//        PurchaseOrder loaded = adapter.loadPurchaseOrderById(poId);
//
//        // then
//        assertThat(loaded.getId()).isEqualTo(poId);
//        assertThat(loaded.getBuyer().id()).isEqualTo(id);
//        assertThat(loaded.getMaterials()).hasSize(2);
//        assertThat(loaded.getPickUpDateTime()).isAfter(LocalDateTime.now());
//    }
//
//
//    @Test
//    void shouldLoadAllPurchaseOrdersOnDate() {
//        LocalDate targetDate = LocalDate.now().plusDays(1);
//
//        PurchaseOrder po1 = new PurchaseOrder(UUID.randomUUID(), new EnterpriseNumber(UUID.randomUUID()), List.of());
//        po1.setPickUpDateTime(LocalDateTime.of(targetDate, LocalTime.of(10, 0)));
//
//        PurchaseOrder po2 = new PurchaseOrder(UUID.randomUUID(), new EnterpriseNumber(UUID.randomUUID()), List.of());
//        po2.setPickUpDateTime(LocalDateTime.of(targetDate, LocalTime.of(12, 0)));
//
//        adapter.savePurchaseOrder(po1);
//        adapter.savePurchaseOrder(po2);
//
//        List<PurchaseOrder> results = adapter.loadAllPurchaseOrderOnDate(targetDate);
//
//        assertThat(results).hasSizeGreaterThanOrEqualTo(2);
//    }
//
//}