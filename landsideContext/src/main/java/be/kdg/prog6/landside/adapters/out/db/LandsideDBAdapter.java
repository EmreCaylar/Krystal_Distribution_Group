package be.kdg.prog6.landside.adapters.out.db;

import be.kdg.prog6.landside.adapters.out.db.entities.AppointmentJPAEntity;
import be.kdg.prog6.landside.adapters.out.db.entities.PayloadDeliveryTicketJPAEntity;
import be.kdg.prog6.landside.adapters.out.db.entities.TruckJPAEntity;
import be.kdg.prog6.landside.adapters.out.db.repositorties.AppointmentRepository;
import be.kdg.prog6.landside.adapters.out.db.repositorties.PayloadDeliveryTicketRepository;
import be.kdg.prog6.landside.adapters.out.db.repositorties.TruckRepository;
import be.kdg.prog6.landside.adapters.out.persistance.mappers.AppointmentMapper;
import be.kdg.prog6.landside.adapters.out.persistance.mappers.PayloadDeliveryTicketMapper;
import be.kdg.prog6.landside.adapters.out.persistance.mappers.TruckMapper;
import be.kdg.prog6.landside.domain.AppointmentStatus;
import be.kdg.prog6.landside.domain.DeliveryAppointment;
import be.kdg.prog6.landside.domain.PayloadDeliveryTicket;
import be.kdg.prog6.landside.domain.Truck;
import be.kdg.prog6.landside.ports.out.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Repository
public class LandsideDBAdapter implements AppointmentPort, SaveLoadedTruck, TruckPort, ConveyorPort, UpdateAppointmentPort, AppointmentLoadAtHourPort, RemoveTruckPort, LoadPDTPort, UpdatePDTPort {
    private final AppointmentRepository appointmentRepository;
    private final TruckRepository truckRepository;
    private final PayloadDeliveryTicketRepository pdtRepository;

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    public LandsideDBAdapter(TruckRepository truckRepository, AppointmentRepository appointmentRepository, PayloadDeliveryTicketRepository pdtRepository) {
        this.truckRepository = truckRepository;
        this.appointmentRepository = appointmentRepository;
        this.pdtRepository = pdtRepository;
    }

    @Override
    public void updateAppointment(DeliveryAppointment deliveryAppointment) {
//        AppointmentJPAEntity appointmentJPA = new AppointmentJPAEntity(deliveryAppointment.getAppointmentId(), deliveryAppointment.getAppointmentTime(), truckRepository.findByLicensePlate(deliveryAppointment.getTruck().getLicensePlate()), deliveryAppointment.getMaterialToBeDelivered(), deliveryAppointment.getAmountToBeDelivered(), deliveryAppointment.getDesignatedWarehouse());
        AppointmentJPAEntity app = AppointmentMapper.toJPA(deliveryAppointment, truckRepository.findByIdEquals(deliveryAppointment.getTruck().getId()));
        appointmentRepository.save(app);
    }


    @Override
    public DeliveryAppointment getAppointment(Truck truck) {
        TruckJPAEntity truckJPA = TruckMapper.toJPAEntity(truck);
        AppointmentJPAEntity appointmentJPA = appointmentRepository.getAppointmentJPAEntityByTruckAndIsCompletedFalseAndStatus(truckJPA, AppointmentStatus.CONFIRMED);

        // Map JPA entity to domain model
        return AppointmentMapper.toDomain(appointmentJPA);
    }

    @Override
    public DeliveryAppointment getAppointmentById(UUID appointmentId) {
        Optional<AppointmentJPAEntity> appointmentJPA = appointmentRepository.findById(appointmentId);
        return appointmentJPA.map(AppointmentMapper::toDomain).orElse(null);
        // Map JPA entity to domain model
    }

    @Override
    public List<DeliveryAppointment> fetchAppointmentOnDate(LocalDate date) {
        return appointmentRepository.findAll().stream()
                .filter(a -> a.getDateTime().toLocalDate().equals(date))
                .map(AppointmentMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<DeliveryAppointment> fetchAppointmentsInProgress(LocalDate date) {
        return appointmentRepository.findAll().stream()
                .filter(a -> a.getDateTime().toLocalDate().equals(date))
                .filter(AppointmentJPAEntity::isOnSite)
                .map(AppointmentMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<DeliveryAppointment> getAppointmentsAtHour(LocalDateTime localDateTime) {
        List<DeliveryAppointment> list = new ArrayList<DeliveryAppointment>();
        List<AppointmentJPAEntity> jpaList = appointmentRepository.getAppointmentJPAEntitiesByDateTimeEqualsAndIsCompletedFalse(localDateTime);
        jpaList.forEach(entity ->
                list.add(AppointmentMapper.toDomain(entity)));
        return list;
    }

    @Override
    public void saveTruck(Truck truck) {
        TruckJPAEntity truckJPA = TruckMapper.toJPAEntity(truck);
        if (truckJPA.getId() == null){
            truckJPA.setId(UUID.randomUUID());
        }

        // Persist the truck
        truckRepository.save(truckJPA);
    }

    @Override
    public Truck findByLicensePlateAndInProgress(String licensePlate) {

        // Fetch the JPA entity from the database
        TruckJPAEntity truckJPA = truckRepository.findByLicensePlateAndIsCompletedFalse(licensePlate);

        // Map JPA entity to domain model
        return TruckMapper.toDomain(truckJPA);
    }

    @Override
    public Truck getTruckById(UUID truckId) {
        TruckJPAEntity truckJPA = truckRepository.findByIdEquals(truckId);

        // Map JPA entity to domain model
        return TruckMapper.toDomain(truckJPA);
    }

    @Override
    public PayloadDeliveryTicketJPAEntity savePDT(PayloadDeliveryTicket ticket) {
        return pdtRepository.save(PayloadDeliveryTicketMapper.toJPA(ticket));
    }

    @Override
    public void removeTruck(String licensePlate) {
        TruckJPAEntity truckJPA = truckRepository.findByLicensePlate(licensePlate);
        if (truckJPA != null) {
            truckRepository.delete(truckJPA);
            logger.info("Truck with license plate {} removed from the database.", licensePlate);
        } else {
            logger.warn("Truck with license plate {} not found in the database.", licensePlate);
        }
    }

    @Override
    public PayloadDeliveryTicket loadPDT(UUID pdtId) {
        return pdtRepository.findById(pdtId)
                .map(PayloadDeliveryTicketMapper::toDomain)
                .orElse(null);
    }

    @Override
    public void updatePDT(PayloadDeliveryTicket payloadDeliveryTicket) {
        pdtRepository.save(PayloadDeliveryTicketMapper.toJPA(payloadDeliveryTicket));
    }
}
