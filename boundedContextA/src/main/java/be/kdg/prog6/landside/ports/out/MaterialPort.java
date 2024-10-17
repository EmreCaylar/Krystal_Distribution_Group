package be.kdg.prog6.landside.ports.out;


import be.kdg.prog6.landside.adapters.out.persistance.RawMaterialDTO;

public interface MaterialPort {
    RawMaterialDTO getMaterialByName(String materialType);
}

