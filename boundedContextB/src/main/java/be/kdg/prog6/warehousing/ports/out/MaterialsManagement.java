package be.kdg.prog6.warehousing.ports.out;

import be.kdg.prog6.warehousing.domain.RawMaterials;

import java.util.List;

public interface MaterialsManagement {
    List<RawMaterials> getAllMaterials();
}
