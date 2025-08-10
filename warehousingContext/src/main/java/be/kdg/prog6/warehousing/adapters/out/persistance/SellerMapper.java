package be.kdg.prog6.warehousing.adapters.out.persistance;

import be.kdg.prog6.warehousing.adapters.out.db.entity.SellerJPAEntity;
import be.kdg.prog6.warehousing.domain.Seller;

public class SellerMapper {
    public static Seller toDomain(SellerJPAEntity sellerJPAEntity){
        return new Seller(
                new Seller.SellerUUID(sellerJPAEntity.getSellerId()),
                sellerJPAEntity.getCompanyName()
        );
    }
    public static SellerJPAEntity toJPA(Seller seller){
        return new SellerJPAEntity(
                seller.getSellerUUID().uuid(),
                seller.getName()
        );
    }
}
