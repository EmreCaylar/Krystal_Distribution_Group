package be.kdg.prog6.warehousing.domain;

import com.fasterxml.jackson.annotation.JsonCreator;

import java.util.UUID;

public class Seller {
    private SellerUUID sellerUUID;
    private String name;

    public record SellerUUID(UUID uuid){

        @JsonCreator
        public SellerUUID(String uuid) {
            this(UUID.fromString(uuid));
        }
    }

    public Seller(SellerUUID sellerUUID, String name) {
        this.sellerUUID = sellerUUID;
        this.name = name;
    }

    public SellerUUID getSellerUUID() {
        return sellerUUID;
    }

    public void setSellerUUID(SellerUUID sellerUUID) {
        this.sellerUUID = sellerUUID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Seller{" +
                "sellerUUID=" + sellerUUID +
                ", name='" + name + '\'' +
                '}';
    }
}
