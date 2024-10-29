package be.kdg.prog6.landside.core;

import be.kdg.prog6.landside.domain.DeliveryAppointment;
import be.kdg.prog6.landside.domain.Truck;
import be.kdg.prog6.landside.domain.Warehouse;
import be.kdg.prog6.landside.ports.in.WeighingBridgeUseCase;
import be.kdg.prog6.landside.ports.out.AppointmentPort;
import be.kdg.prog6.landside.ports.out.TruckPort;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class WeighingBridgeImpl implements WeighingBridgeUseCase {
    private AppointmentPort appointmentPort;
    private TruckPort truckPort;

    public WeighingBridgeImpl(AppointmentPort appointmentPort, TruckPort truckPort) {
        this.appointmentPort = appointmentPort;
        this.truckPort = truckPort;
    }

    @Override
    public boolean weightIn(String licensePlate, float weight) {
        Truck truck = truckPort.getTruck(licensePlate);
        DeliveryAppointment appointment = appointmentPort.getAppointment(truck);
        appointment.setWeight(weight);




        return appointment.weightChecksOnIn();
    }

    @Override
    public void weighOut() {

    }

    @Override
    public UUID getWarehouse(String licensePlate) {
        return appointmentPort.getAppointment(truckPort.getTruck(licensePlate)).getDesignatedWarehouse();
    }
}
