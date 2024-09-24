package be.kdg.prog6.boundedcontextB.domain;

public class RawMaterial {
    RawMaterialType type;
    float quantity;

    float totalStoragePricePerDay(){
        return type.storagePricePerDay * quantity;
    }
}
