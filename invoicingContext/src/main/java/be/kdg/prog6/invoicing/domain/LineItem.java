package be.kdg.prog6.invoicing.domain;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public class LineItem {
    private final UUID materialId;
    private final UUID warehouseId;
    private final String materialName;
    private final double amountInTons;
    private final LocalDate date;
    private final BigDecimal charge;

    public LineItem(UUID materialId, UUID warehouseId, String materialName,
                           double amountInTons, LocalDate date, BigDecimal charge) {
        this.materialId = materialId;
        this.warehouseId = warehouseId;
        this.materialName = materialName;
        this.amountInTons = amountInTons;
        this.date = date;
        this.charge = charge;
    }

    public BigDecimal getCharge() {
        return charge;
    }
}
