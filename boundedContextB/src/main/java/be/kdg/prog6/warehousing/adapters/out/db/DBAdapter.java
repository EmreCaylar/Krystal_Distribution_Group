package be.kdg.prog6.warehousing.adapters.out.db;

import be.kdg.prog6.common.util.GenericMapper;
import be.kdg.prog6.warehousing.adapters.out.persistance.WarehouseMapper;
import be.kdg.prog6.warehousing.domain.RawMaterials;
import be.kdg.prog6.warehousing.domain.Warehouse;
import be.kdg.prog6.warehousing.domain.WarehouseActivity;
import be.kdg.prog6.warehousing.ports.in.IncomingShipmentCommand;
import be.kdg.prog6.warehousing.ports.out.*;
import org.springframework.stereotype.Repository;

import javax.swing.text.html.Option;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class DBAdapter implements RegisterShipment, MaterialsManagement, WarehouseManagement, WarehouseLoadPort, UpdateWarehouseStockPort, WarehouseActivityCreatePort {

    private final RawMaterialRepository rawMaterialRepository;
    private final WarehouseRepository warehouseRepository;
    private final WarehouseActivityRepository warehouseActivityRepository;

    public DBAdapter(RawMaterialRepository rawMaterialRepository, WarehouseRepository warehouseRepository, WarehouseActivityRepository warehouseActivityRepository) {
        this.rawMaterialRepository = rawMaterialRepository;
        this.warehouseRepository = warehouseRepository;
        this.warehouseActivityRepository = warehouseActivityRepository;
    }

    @Override
    public void saveShipment(IncomingShipmentCommand incomingShipmentCommand) {


    }

    @Override
    public List<RawMaterials> getAllMaterials() {

        List<RawMaterials> list = new ArrayList<>();
        List<RawMaterialJPAEntity> jpaList = rawMaterialRepository.findAll();
        jpaList.forEach(entity ->
                list.add(GenericMapper.map(entity, RawMaterials.class)));
        return list;
    }

    @Override
    public Optional<WarehouseJPAEntity> findById(UUID id) {
        return warehouseRepository.findById(id);
    }

    @Override
    public Optional<Warehouse> LoadWarehouseOfId(Warehouse.WarehouseUUID warehouseUUID) {
        Optional<WarehouseJPAEntity> warehouseJPA = warehouseRepository.findById(warehouseUUID.uuid());
        if(warehouseJPA.isEmpty()){
            return Optional.empty();
        }
        Warehouse warehouse = WarehouseMapper.toDomain(warehouseJPA.get());
        List<WarehouseJPAActivity> warehouseJPAActivities = warehouseActivityRepository.findByWarehouse(warehouse.getWarehouseId().uuid());

        for (WarehouseJPAActivity warehouseJPAActivity : warehouseJPAActivities) {
            warehouse.addWarehouseActivity(new WarehouseActivity(warehouseJPAActivity.getWarehouseAction(), warehouseJPAActivity.getAmount(), warehouseJPAActivity.getPit()));
        }

        return Optional.of(warehouse);
    }

    @Override
    public void updateWarehouse(Warehouse warehouse) {

    }

    @Override
    public void createWarehouseActivity(Warehouse.WarehouseUUID warehouseUUID, WarehouseActivity warehouseActivity) {
        WarehouseJPAActivity warehouseJPAActivity = new WarehouseJPAActivity();
        warehouseJPAActivity.setWarehouse(warehouseUUID.uuid());
        warehouseJPAActivity.setAmount(warehouseActivity.amount());
        warehouseJPAActivity.setPit(warehouseActivity.dateTime());
        warehouseJPAActivity.setWarehouseAction(warehouseActivity.action());
        warehouseActivityRepository.save(warehouseJPAActivity);
    }
}
