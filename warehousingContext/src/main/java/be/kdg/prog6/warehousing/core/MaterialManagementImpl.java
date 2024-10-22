package be.kdg.prog6.warehousing.core;

import be.kdg.prog6.warehousing.domain.RawMaterials;
import be.kdg.prog6.warehousing.ports.in.MaterialManagementUseCase;
import be.kdg.prog6.warehousing.ports.out.MaterialsManagement;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MaterialManagementImpl implements MaterialManagementUseCase {
    private final MaterialsManagement materialsManagement;

    public MaterialManagementImpl(MaterialsManagement materialsManagement) {
        this.materialsManagement = materialsManagement;
    }

    @Override
    public List<RawMaterials> getAllMaterials() {
        return materialsManagement.getAllMaterials();
    }
}
