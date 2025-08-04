package be.kdg.prog6.waterside.core;

import be.kdg.prog6.waterside.domain.EnterpriseNumber;
import be.kdg.prog6.waterside.domain.MaterialLine;
import be.kdg.prog6.waterside.domain.PurchaseOrder;
import be.kdg.prog6.waterside.events.CreatePurchaseOrderCommand;
import be.kdg.prog6.waterside.events.MaterialLineCommand;
import be.kdg.prog6.waterside.ports.in.CreatePurchaseOrderUseCase;
import be.kdg.prog6.waterside.ports.out.PurchaseOrderSavePort;
import org.springframework.stereotype.Service;

@Service
public class CreatePurchaseOrderImpl implements CreatePurchaseOrderUseCase {
    private final PurchaseOrderSavePort purchaseOrderSavePort;

    public CreatePurchaseOrderImpl(PurchaseOrderSavePort purchaseOrderSavePort) {
        this.purchaseOrderSavePort = purchaseOrderSavePort;
    }

    @Override
    public PurchaseOrder createPurchaseOrder(CreatePurchaseOrderCommand purchaseOrder) {

        PurchaseOrder newPurchaseOrder = new PurchaseOrder(
                purchaseOrder.getId(),
                new EnterpriseNumber(purchaseOrder.getBuyerId()),
                purchaseOrder.getMaterials().stream()
                        .map(material -> new MaterialLine(material.getMaterial(), material.getAmountInTons(), material.getPricePerTonn()))
                        .toList(),
                purchaseOrder.getPickUpDateTime(),
                purchaseOrder.getSellerId()
        );
        return purchaseOrderSavePort.savePurchaseOrder(newPurchaseOrder);
    }
}
