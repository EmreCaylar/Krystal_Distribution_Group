package be.kdg.prog6.warehousing.adapters.out.db;

import be.kdg.prog6.common.util.GenericMapper;
import be.kdg.prog6.warehousing.domain.RawMaterials;
import be.kdg.prog6.warehousing.ports.out.MaterialsManagement;
import be.kdg.prog6.warehousing.ports.out.RegisterShipment;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class DBAdapter implements RegisterShipment, MaterialsManagement {

    private final RawMaterialRepository rawMaterialRepository;

    public DBAdapter(RawMaterialRepository rawMaterialRepository) {
        this.rawMaterialRepository = rawMaterialRepository;
    }

    @Override
    public void saveShipment() {

    }

    @Override
    public List<RawMaterials> getAllMaterials() {

        List<RawMaterials> list = new ArrayList<>();
        List<RawMaterialJPAEntity> jpaList = rawMaterialRepository.findAll();
        jpaList.forEach(entity ->
                list.add(GenericMapper.map(entity, RawMaterials.class)));
        return list;
    }
}
