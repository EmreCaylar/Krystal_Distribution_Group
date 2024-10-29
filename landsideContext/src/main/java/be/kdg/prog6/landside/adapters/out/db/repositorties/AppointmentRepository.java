package be.kdg.prog6.landside.adapters.out.db.repositorties;

import be.kdg.prog6.landside.adapters.out.db.entities.AppointmentJPAEntity;
import be.kdg.prog6.landside.adapters.out.db.entities.TruckJPAEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public interface AppointmentRepository extends JpaRepository<AppointmentJPAEntity, UUID> {
    AppointmentJPAEntity getAppointmentJPAEntityByTruckAndIsCompletedFalse(TruckJPAEntity truck);

    List<AppointmentJPAEntity> getAppointmentJPAEntitiesByDateTimeEqualsAndIsCompletedFalse(LocalDateTime localDateTime);
}
