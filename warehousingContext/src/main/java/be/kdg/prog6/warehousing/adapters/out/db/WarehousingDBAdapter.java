package be.kdg.prog6.warehousing.adapters.out.db;

import be.kdg.prog6.common.util.GenericMapper;
import be.kdg.prog6.warehousing.adapters.out.db.entity.RawMaterialJPAEntity;
import be.kdg.prog6.warehousing.adapters.out.db.entity.SellerJPAEntity;
import be.kdg.prog6.warehousing.adapters.out.db.entity.WarehouseJPAActivity;
import be.kdg.prog6.warehousing.adapters.out.db.entity.WarehouseJPAEntity;
import be.kdg.prog6.warehousing.adapters.out.db.repository.RawMaterialRepository;
import be.kdg.prog6.warehousing.adapters.out.db.repository.SellerRepository;
import be.kdg.prog6.warehousing.adapters.out.db.repository.WarehouseActivityRepository;
import be.kdg.prog6.warehousing.adapters.out.db.repository.WarehouseRepository;
import be.kdg.prog6.warehousing.adapters.out.persistance.SellerMapper;
import be.kdg.prog6.warehousing.adapters.out.persistance.WarehouseMapper;
import be.kdg.prog6.warehousing.domain.RawMaterials;
import be.kdg.prog6.warehousing.domain.Seller;
import be.kdg.prog6.warehousing.domain.Warehouse;
import be.kdg.prog6.warehousing.domain.WarehouseActivity;
import be.kdg.prog6.warehousing.events.commands.IncomingShipmentCommand;
import be.kdg.prog6.warehousing.events.events.SellerWarehousesEvent;
import be.kdg.prog6.warehousing.events.events.WarehouseData;
import be.kdg.prog6.warehousing.ports.out.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.stream.Collectors;

@Repository
public class WarehousingDBAdapter implements RegisterShipment, LoadMaterialsPort, WarehouseLoadPort, UpdateWarehouseStockPort, WarehouseActivityCreatePort, LoadSellersPort {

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
        Optional<SellerJPAEntity> seller = sellerRepository.findById(sellerUUID.uuid());

        List<WarehouseJPAEntity> warehouseJPA = warehouseRepository.findWarehouseJPAEntityByOwnedByAndMaterial(seller, rawMaterials);
        List<Warehouse> warehouseList = new ArrayList<>();

        for (WarehouseJPAEntity warehouseJPAEntity : warehouseJPA) {
            Warehouse domainWarehouse = WarehouseMapper.toDomain(warehouseJPAEntity);

            // Fetch and add activity history
            List<WarehouseJPAActivity> activities = warehouseActivityRepository.findByWarehouse(warehouseJPAEntity.getWarehouseUUID());
            for (WarehouseJPAActivity activity : activities) {
                domainWarehouse.addWarehouseActivity(
                        new WarehouseActivity(activity.getWarehouseAction(), activity.getAmount(), activity.getPit())
                );
            }

            warehouseList.add(domainWarehouse);
        }

        return warehouseList;
    }

    @Override
    public SellerWarehousesEvent LoadAllAndMap() {
        List<WarehouseJPAEntity> warehouseJPAs = warehouseRepository.findAll();

        Map<UUID, List<WarehouseJPAActivity>> activitiesByWarehouseId =
                warehouseActivityRepository.findAll().stream()
                        .collect(Collectors.groupingBy(WarehouseJPAActivity::getWarehouse));

        Map<UUID, Map<UUID, WarehouseData>> map =
                warehouseJPAs.stream()
                        .map(wJpa -> {
                            UUID warehouseId = wJpa.getWarehouseUUID();

                            List<WarehouseActivity> activities = activitiesByWarehouseId
                                    .getOrDefault(warehouseId, List.of())
                                    .stream()
                                    .sorted(Comparator.comparing(WarehouseJPAActivity::getPit))
                                    .map(a -> new WarehouseActivity(a.getWarehouseAction(), a.getAmount(), a.getPit()))
                                    .toList();
                            WarehouseData warehouseData = new WarehouseData(wJpa.getMaterial().getPricePerTon(), wJpa.getMaterial().getName(), activities);

                            return Map.entry(
                                    wJpa.getOwnedBy().getSellerId(),
                                    Map.entry(warehouseId, warehouseData)
                            );
                        })
                        .collect(Collectors.groupingBy(
                                Map.Entry::getKey,
                                Collectors.toMap(
                                        e -> e.getValue().getKey(),
                                        e -> e.getValue().getValue()
                                )
                        ));

        return new SellerWarehousesEvent(map);
    }

    @Override
    public List<Warehouse> LoadAllWarehouses() {
        List<WarehouseJPAEntity> warehouseJPA = warehouseRepository.findAll();
        List<Warehouse> warehouseList = new ArrayList<>();

        for (WarehouseJPAEntity warehouseJPAEntity : warehouseJPA) {
            Warehouse domainWarehouse = WarehouseMapper.toDomain(warehouseJPAEntity);

            // Fetch and add activity history
            List<WarehouseJPAActivity> activities = warehouseActivityRepository.findByWarehouse(warehouseJPAEntity.getWarehouseUUID());
            for (WarehouseJPAActivity activity : activities) {
                domainWarehouse.addWarehouseActivity(
                        new WarehouseActivity(activity.getWarehouseAction(), activity.getAmount(), activity.getPit())
                );
            }

            warehouseList.add(domainWarehouse);
        }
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

    @Override
    public List<Seller> fetchAllSellers() {
        return sellerRepository.findAll()
            .stream()
            .map(SellerMapper::toDomain)
            .toList();
    }
}
