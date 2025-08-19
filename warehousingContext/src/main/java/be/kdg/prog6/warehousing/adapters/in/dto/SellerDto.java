package be.kdg.prog6.warehousing.adapters.in.dto;

import java.util.UUID;

public record SellerDto(
        UUID sellerId,
        String sellerName
) {}