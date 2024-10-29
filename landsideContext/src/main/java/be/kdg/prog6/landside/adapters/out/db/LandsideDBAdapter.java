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
import be.kdg.prog6.landside.domain.DeliveryAppointment;
import be.kdg.prog6.landside.domain.PayloadDeliveryTicket;
import be.kdg.prog6.landside.domain.Truck;
import be.kdg.prog6.landside.ports.out.AppointmentPort;
import be.kdg.prog6.landside.ports.out.ConveyorPort;
import be.kdg.prog6.landside.ports.out.SaveLoadedTruck;
import be.kdg.prog6.landside.ports.out.TruckPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Repository
public class LandsideDBAdapter implements AppointmentPort, SaveLoadedTruck, TruckPort, ConveyorPort {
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
    public void SaveAppointment(DeliveryAppointment deliveryAppointment) {
        logger.error("appointment before saving: {}", deliveryAppointment);

//        AppointmentJPAEntity appointmentJPA = new AppointmentJPAEntity(deliveryAppointment.getAppointmentId(), deliveryAppointment.getAppointmentTime(), truckRepository.findByLicensePlate(deliveryAppointment.getTruck().getLicensePlate()), deliveryAppointment.getMaterialToBeDelivered(), deliveryAppointment.getAmountToBeDelivered(), deliveryAppointment.getDesignatedWarehouse());
        AppointmentJPAEntity app = AppointmentMapper.toJPA(deliveryAppointment, truckRepository.findByLicensePlate(deliveryAppointment.getTruck().getLicensePlate()));
        logger.error("to save: {}", app);
        appointmentRepository.save(app);
    }


    @Override
    public DeliveryAppointment getAppointment(Truck truck) {
        TruckJPAEntity truckJPA = TruckMapper.toJPAEntity(truck);
        AppointmentJPAEntity appointmentJPA = appointmentRepository.getAppointmentJPAEntityByTruckAndIsCompletedFalse(truckJPA);

        // Map JPA entity to domain model
        return AppointmentMapper.toDomain(appointmentJPA);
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
    public void SaveTruck(Truck truck) {
        TruckJPAEntity truckJPA = TruckMapper.toJPAEntity(truck);
        if (truckJPA.getId() == null){
            truckJPA.setId(UUID.randomUUID());
        }

        // Persist the truck
        truckRepository.save(truckJPA);
    }

    @Override
    public Truck getTruck(String licensePlate) {
        // Fetch the JPA entity from the database
        TruckJPAEntity truckJPA = truckRepository.findByLicensePlate(licensePlate);

        // Map JPA entity to domain model
        return TruckMapper.toDomain(truckJPA);
    }

    @Override
    public PayloadDeliveryTicketJPAEntity savePDT(PayloadDeliveryTicket ticket) {
        return pdtRepository.save(PayloadDeliveryTicketMapper.toJPA(ticket));
    }
}
