package be.kdg.prog6.waterside.adapters.out;

import be.kdg.prog6.waterside.adapters.out.entity.PurchaseOrderJPAEntity;
import be.kdg.prog6.waterside.adapters.out.entity.ShippingOrderJPAEntity;
import be.kdg.prog6.waterside.adapters.out.persistance.mappers.PurchaseOrderMapper;
import be.kdg.prog6.waterside.adapters.out.persistance.mappers.ShippingOrderMapper;
import be.kdg.prog6.waterside.adapters.out.repository.MaterialLineRepo;
import be.kdg.prog6.waterside.adapters.out.repository.PurchaseOrderRepo;
import be.kdg.prog6.waterside.adapters.out.repository.ShippingOrderRepo;
import be.kdg.prog6.waterside.domain.PurchaseOrder;
import be.kdg.prog6.waterside.domain.ShippingOrder;
import be.kdg.prog6.waterside.ports.out.PurchaseOrderLoadPort;
import be.kdg.prog6.waterside.ports.out.PurchaseOrderSavePort;
import be.kdg.prog6.waterside.ports.out.ShippingOrderLoadPort;
import be.kdg.prog6.waterside.ports.out.ShippingOrderSavePort;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Repository
public class WatersideDBAdapter implements ShippingOrderLoadPort, ShippingOrderSavePort, PurchaseOrderLoadPort, PurchaseOrderSavePort {
private final ShippingOrderRepo shippingOrderRepo;
private final PurchaseOrderRepo purchaseOrderRepo;
private final MaterialLineRepo materialLineRepo;

    public WatersideDBAdapter(ShippingOrderRepo shippingOrderRepo, PurchaseOrderRepo purchaseOrderRepo, MaterialLineRepo materialLineRepo) {
        this.shippingOrderRepo = shippingOrderRepo;
        this.purchaseOrderRepo = purchaseOrderRepo;
        this.materialLineRepo = materialLineRepo;
    }

    @Override
    public ShippingOrder loadShippingOrderById(UUID shippingOrderId) {
        ShippingOrderJPAEntity shippingOrderEntity = shippingOrderRepo.findById(shippingOrderId)
                .orElseThrow(() -> new IllegalArgumentException("Shipping order not found with ID: " + shippingOrderId));

        return ShippingOrderMapper.toDomain(shippingOrderEntity);
    }

    @Override
    public ShippingOrder loadByPurchaseOrderId(PurchaseOrder purchaseOrder) {
        return shippingOrderRepo
                .findByPurchaseOrder(PurchaseOrderMapper.toJPA(purchaseOrder))
                .map(ShippingOrderMapper::toDomain)
                .orElseThrow(() -> new EntityNotFoundException(
                        "ShippingOrder not found for purchase order " + purchaseOrder.getId()
                ));
    }


    @Override
    public List<ShippingOrder> loadAllShippingOrderOnDate(LocalDate date) {
        return shippingOrderRepo.findAll().stream()
                .filter(po -> po.getExpectedTimeOfArrival().toLocalDate().equals(date)).map(ShippingOrderMapper::toDomain).toList();
    }

    @Override
    public void saveShippingOrder(ShippingOrder shippingOrder) {
        ShippingOrderJPAEntity shippingOrderEntity = ShippingOrderMapper.toJPA(shippingOrder);
        shippingOrderRepo.save(shippingOrderEntity);
    }

    @Override
    public PurchaseOrder loadPurchaseOrderById(UUID purchaseOrderId) {
        PurchaseOrderJPAEntity po = purchaseOrderRepo.findById(purchaseOrderId).orElseThrow(() ->
            new IllegalArgumentException("Purchase order not found with ID: " + purchaseOrderId));
        return PurchaseOrderMapper.toDomain(po);
    }

    @Override
    public List<PurchaseOrder> loadAllPurchaseOrderOnDate(LocalDate date) {
        return purchaseOrderRepo.findAll().stream()
                .filter(po -> po.getPickUpDateTime().toLocalDate().equals(date)).map(PurchaseOrderMapper::toDomain).toList();
    }

    @Override
    public PurchaseOrder savePurchaseOrder(PurchaseOrder purchaseOrder) {
        PurchaseOrderJPAEntity poEntity = PurchaseOrderMapper.toJPA(purchaseOrder);
        purchaseOrderRepo.save(poEntity);
        return PurchaseOrderMapper.toDomain(poEntity);
    }

    @Override
    public void updatePurchaseOrder(PurchaseOrder purchaseOrder) {

    }

    @Override
    public void deletePurchaseOrder(UUID purchaseOrderId) {

    }
}
