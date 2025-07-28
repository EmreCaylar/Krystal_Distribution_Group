package be.kdg.prog6.landside.adapters.out.db.repositorties;

import be.kdg.prog6.landside.adapters.out.db.entities.AppointmentJPAEntity;
import be.kdg.prog6.landside.adapters.out.db.entities.TruckJPAEntity;
import be.kdg.prog6.landside.domain.AppointmentStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public interface AppointmentRepository extends JpaRepository<AppointmentJPAEntity, UUID> {
//    TODO: get only accepted appointments instead of all: add AndStatusIsAccepted
    AppointmentJPAEntity getAppointmentJPAEntityByTruckAndIsCompletedFalseAndStatus(TruckJPAEntity truck,
                                                                                     AppointmentStatus status);

    List<AppointmentJPAEntity> getAppointmentJPAEntitiesByDateTimeEqualsAndIsCompletedFalse(LocalDateTime localDateTime);
}
