package be.kdg.prog6.waterside.adapters.in.dto.mapper;

import be.kdg.prog6.waterside.adapters.in.dto.MaterialLineDTO;
import be.kdg.prog6.waterside.adapters.in.dto.PurchaseOrderDto;
import be.kdg.prog6.waterside.adapters.in.dto.ShippingOrderDto;
import be.kdg.prog6.waterside.domain.PurchaseOrder;
import be.kdg.prog6.waterside.domain.ShippingOrder;

public class PurchaseOrderDtoMapper {
    public static PurchaseOrderDto toDto(PurchaseOrder po) {
        if (po == null) return null;

        return new PurchaseOrderDto(
                po.getId(),
                po.getBuyer().id(),
                po.getMaterials().stream().map(line -> new MaterialLineDTO(
                        line.material(),
                        line.amountInTons(),
                        line.pricePerTonn())).toList(),
                po.getPickUpDateTime(),
                po.getSellerId(),
                null
        );
    }
}
