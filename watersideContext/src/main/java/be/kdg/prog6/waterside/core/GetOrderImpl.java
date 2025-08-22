package be.kdg.prog6.waterside.core;

import be.kdg.prog6.waterside.adapters.in.dto.MaterialLineDTO;
import be.kdg.prog6.waterside.adapters.in.dto.PurchaseOrderDto;
import be.kdg.prog6.waterside.adapters.in.dto.mapper.ShippingOrderDtoMapper;
import be.kdg.prog6.waterside.domain.PurchaseOrder;
import be.kdg.prog6.waterside.domain.ShippingOrder;
import be.kdg.prog6.waterside.ports.in.GetOrderUseCase;
import be.kdg.prog6.waterside.ports.out.PurchaseOrderLoadPort;
import be.kdg.prog6.waterside.ports.out.ShippingOrderLoadPort;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class GetOrderImpl implements GetOrderUseCase {
    private final PurchaseOrderLoadPort purchaseOrderLoadPort;
    private final ShippingOrderLoadPort shippingOrderLoadPort;

    public GetOrderImpl(PurchaseOrderLoadPort purchaseOrderLoadPort, ShippingOrderLoadPort shippingOrderLoadPort) {
        this.purchaseOrderLoadPort = purchaseOrderLoadPort;
        this.shippingOrderLoadPort = shippingOrderLoadPort;
    }

    @Override
    public List<PurchaseOrder> getAllPurchaseOrdersOfDate(LocalDate date) {
        return purchaseOrderLoadPort.loadAllPurchaseOrderOnDate(date);
    }

    @Override
    public List<ShippingOrder> getAllShippingOrdersOfDate(LocalDate date) {
        return shippingOrderLoadPort.loadAllShippingOrderOnDate(date);
    }

    @Override
    public List<PurchaseOrderDto> getPurchaseOrdersByDate(LocalDate date) {
        List<PurchaseOrder> purchaseOrders = getAllPurchaseOrdersOfDate(date);
        List<ShippingOrder> shippingOrders = getAllShippingOrdersOfDate(date);

        Map<UUID, ShippingOrder> shippingOrderMap = shippingOrders.stream()
                .collect(Collectors.toMap(
                        so -> so.getPurchaseOrder().getId(),
                        Function.identity()
                ));

        return purchaseOrders.stream()
                .map(po -> mapToDto(po, shippingOrderMap.get(po.getId())))
                .collect(Collectors.toList());
    }
    private PurchaseOrderDto mapToDto(PurchaseOrder po, ShippingOrder shippingOrder) {
        PurchaseOrderDto dto = new PurchaseOrderDto();
        dto.setId(po.getId());
        dto.setBuyerId(po.getBuyer().id());
        dto.setMaterials(po.getMaterials().stream()
                .map(MaterialLineDTO::fromDomain)
                .collect(Collectors.toList()));
        dto.setPickUpDateTime(po.getPickUpDateTime());
        dto.setSellerId(po.getSellerId());

        if (shippingOrder != null) {
            dto.setShippingOrderDto(ShippingOrderDtoMapper.toDto(shippingOrder));
        }
        return dto;
    }
    @Override
    public ShippingOrder getShippingOrderOfPurchaseOrder(UUID purchaseOrder) {
        return shippingOrderLoadPort.loadByPurchaseOrderId(purchaseOrderLoadPort.loadPurchaseOrderById(purchaseOrder));
    }
}
