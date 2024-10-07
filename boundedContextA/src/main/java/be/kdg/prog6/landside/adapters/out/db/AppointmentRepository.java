package be.kdg.prog6.landside.adapters.out.db;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface AppointmentRepository extends JpaRepository<AppointmentJPAEntity, UUID> {
    AppointmentJPAEntity getAppointmentJPAEntityByTruckAndIsCompletedFalse(TruckJPAEntity truck);
}
