package be.kdg.prog6.warehousing.ports.in;

import be.kdg.prog6.warehousing.domain.RawMaterials;

import java.util.List;

public interface MaterialManagementUseCase {
    List<RawMaterials> getAllMaterials();
}
