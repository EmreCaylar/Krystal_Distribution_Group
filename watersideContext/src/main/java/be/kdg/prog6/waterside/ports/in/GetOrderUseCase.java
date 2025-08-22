package be.kdg.prog6.waterside.ports.in;

import be.kdg.prog6.waterside.adapters.in.dto.PurchaseOrderDto;
import be.kdg.prog6.waterside.domain.PurchaseOrder;
import be.kdg.prog6.waterside.domain.ShippingOrder;
import org.springframework.cglib.core.Local;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public interface GetOrderUseCase {
    List<PurchaseOrder> getAllPurchaseOrdersOfDate(LocalDate date);
    List<ShippingOrder> getAllShippingOrdersOfDate(LocalDate date);
    List<PurchaseOrderDto> getPurchaseOrdersByDate(LocalDate date);
    ShippingOrder getShippingOrderOfPurchaseOrder(UUID purchaseOrder);
}
