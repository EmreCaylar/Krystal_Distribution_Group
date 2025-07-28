package be.kdg.prog6.landside.adapters.out.db.repositorties;

import be.kdg.prog6.landside.adapters.out.db.entities.TruckJPAEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface TruckRepository extends JpaRepository<TruckJPAEntity, String> {
    TruckJPAEntity findByLicensePlate(String licensePlate);
    TruckJPAEntity findByLicensePlateAndIsCompletedFalse(String licensePlate);
    TruckJPAEntity findByIdEquals(UUID id);



}
