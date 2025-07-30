package be.kdg.prog6.waterside.domain;

import java.util.List;
import java.util.UUID;

public class PurchaseOrder {
    private final UUID id;
    private final EnterpriseNumber buyer;
    private final List<MaterialLine> materials;

    public PurchaseOrder(UUID id, EnterpriseNumber buyer, List<MaterialLine> materials) {
        this.id = id;
        this.buyer = buyer;
        this.materials = materials;
    }

    public UUID getId() {
        return id;
    }

    public EnterpriseNumber getBuyer() {
        return buyer;
    }

    public List<MaterialLine> getMaterials() {
        return materials;
    }
}
