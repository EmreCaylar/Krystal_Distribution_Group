package be.kdg.prog6.warehousing.ports.out;

import be.kdg.prog6.warehousing.domain.Seller;

import java.util.List;

public interface LoadSellersPort {
    List<Seller> fetchAllSellers();
}
