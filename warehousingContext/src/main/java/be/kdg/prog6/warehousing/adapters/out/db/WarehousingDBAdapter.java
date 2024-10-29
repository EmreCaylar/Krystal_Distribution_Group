package be.kdg.prog6.warehousing.adapters.out.db;

import be.kdg.prog6.common.util.GenericMapper;
import be.kdg.prog6.warehousing.adapters.out.persistance.WarehouseMapper;
import be.kdg.prog6.warehousing.domain.RawMaterials;
import be.kdg.prog6.warehousing.domain.Seller;
import be.kdg.prog6.warehousing.domain.Warehouse;
import be.kdg.prog6.warehousing.domain.WarehouseActivity;
import be.kdg.prog6.warehousing.adapters.in.messaging.commands.IncomingShipmentCommand;
import be.kdg.prog6.warehousing.ports.out.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class WarehousingDBAdapter implements RegisterShipment, MaterialsManagement, WarehouseLoadPort, UpdateWarehouseStockPort, WarehouseActivityCreatePort {

    private static final Logger log = LoggerFactory.getLogger(WarehousingDBAdapter.class);
    private final RawMaterialRepository rawMaterialRepository;
    private final WarehouseRepository warehouseRepository;
    private final WarehouseActivityRepository warehouseActivityRepository;
    private final SellerRepository sellerRepository;

    public WarehousingDBAdapter(RawMaterialRepository rawMaterialRepository, WarehouseRepository warehouseRepository, WarehouseActivityRepository warehouseActivityRepository, SellerRepository sellerRepository) {
        this.rawMaterialRepository = rawMaterialRepository;
        this.warehouseRepository = warehouseRepository;
        this.warehouseActivityRepository = warehouseActivityRepository;
        this.sellerRepository = sellerRepository;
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
    public Optional<Warehouse> LoadWarehouseOfId(Warehouse.WarehouseUUID warehouseUUID) {
        Optional<WarehouseJPAEntity> warehouseJPA = warehouseRepository.findById(warehouseUUID.uuid());
        log.debug("loading warehouse of id: {} got: {}", warehouseUUID, warehouseJPA);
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
    public List<Warehouse> LoadWarehouseOfIdWithMaterial(Seller.SellerUUID sellerUUID, String material) {
        RawMaterialJPAEntity rawMaterials = rawMaterialRepository.findByName(material);
//        log.debug("rawMaterial: {}", rawMaterials);
        Optional<SellerJPAEntity> seller = sellerRepository.findById(sellerUUID.uuid());
//        log.debug("Seller: {}", seller);
        List<WarehouseJPAEntity> warehouseJPA = warehouseRepository.findWarehouseJPAEntityByOwnedByAndMaterial(seller, rawMaterials);
        List<Warehouse> warehouseList = new ArrayList<>();
        warehouseJPA.forEach(warehouseJPAEntity -> warehouseList.add(WarehouseMapper.toDomain(warehouseJPAEntity)));
//        log.debug("warehouses: {}", warehouseList);
        return warehouseList;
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
