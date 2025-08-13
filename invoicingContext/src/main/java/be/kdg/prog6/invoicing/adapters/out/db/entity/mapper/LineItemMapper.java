package be.kdg.prog6.invoicing.adapters.out.db.entity.mapper;

import be.kdg.prog6.invoicing.adapters.out.db.entity.LineItemJpaEntity;
import be.kdg.prog6.invoicing.domain.LineItem;

import javax.sound.sampled.Line;

public class LineItemMapper {
    public static LineItem toDomain(LineItemJpaEntity lineItemJpaEntity){
        return new LineItem(
                lineItemJpaEntity.getUuid(),
                lineItemJpaEntity.getMaterialName(),
                lineItemJpaEntity.getAmountInTons(),
                lineItemJpaEntity.getDateOfArrival(),
                lineItemJpaEntity.getDaysOfStorage(),
                lineItemJpaEntity.getCharge(),
                lineItemJpaEntity.isActiveForStorage(),
                lineItemJpaEntity.getEndDate()
        );
    }
    public static LineItemJpaEntity toJPA(LineItem lineItem){
        return new LineItemJpaEntity(
                lineItem.getUuid(),
                lineItem.getMaterialName(),
                lineItem.getAmountInTons(),
                lineItem.getDateOfArrival(),
                lineItem.getDaysOfStorage(),
                lineItem.getCharge(),
                lineItem.isActiveForStorage(),
                lineItem.getEndDate()
        );
    }
}
