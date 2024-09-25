package be.kdg.prog6.landside.adapters.out.db;

import be.kdg.prog6.landside.domain.DeliveryAppointment;
import be.kdg.prog6.landside.domain.Truck;
import be.kdg.prog6.landside.ports.out.SaveLoadedTruck;
import be.kdg.prog6.landside.ports.out.SaveMadeAppointment;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

@Repository
public class DBAdapter implements SaveMadeAppointment, SaveLoadedTruck {
    private final AppointmentRepository appointmentRepository;
    private final TruckRepository truckRepository;

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    public DBAdapter(TruckRepository truckRepository, AppointmentRepository appointmentRepository) {
        this.truckRepository = truckRepository;
        this.appointmentRepository = appointmentRepository;
    }

    @Override
    public void SaveAppointment(DeliveryAppointment deliveryAppointment) {

        AppointmentJPAEntity appointmentJPA = new AppointmentJPAEntity(deliveryAppointment.getAppointmentId(), deliveryAppointment.getAppointmentTime(), truckRepository.findByLicensePlate(deliveryAppointment.getTruck().getLicensePlate()));
        appointmentRepository.save(appointmentJPA);
    }

    @Override
    public void SaveTruck(Truck truck) {
        TruckJPAEntity truckJPA = new TruckJPAEntity(truck.getLicensePlate(), truck.getGrossWeight(), truck.getNetWeight());
        truckRepository.save(truckJPA);
    }
}
