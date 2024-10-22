package be.kdg.prog6.landside.adapters.out.db;

import org.springframework.data.jpa.repository.JpaRepository;

public interface TruckRepository extends JpaRepository<TruckJPAEntity, String> {
    TruckJPAEntity findByLicensePlate(String licensePlate);

}
