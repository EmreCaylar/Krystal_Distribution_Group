package be.kdg.prog6.waterside.ports.out;

import be.kdg.prog6.waterside.domain.PurchaseOrder;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public interface PurchaseOrderLoadPort {
    PurchaseOrder loadPurchaseOrderById(UUID purchaseOrderId);
    List<PurchaseOrder> loadAllPurchaseOrderOnDate(LocalDate date);
}
