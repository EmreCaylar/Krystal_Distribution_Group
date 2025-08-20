package be.kdg.prog6.landside.core;

import be.kdg.prog6.landside.events.eventEntity.DeliveryEvent;
import be.kdg.prog6.landside.domain.DeliveryAppointment;
import be.kdg.prog6.landside.domain.PayloadDeliveryTicket;
import be.kdg.prog6.landside.domain.Truck;
import be.kdg.prog6.landside.ports.in.ConveyorUseCase;
import be.kdg.prog6.landside.ports.out.*;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class ConveyorFunctionImpl implements ConveyorUseCase {
    private AppointmentPort appointmentPort;
    private TruckPort truckPort;
    private ConveyorPort conveyorPort;
    private DeliveryEventPort deliveryEvent;
    private UpdateAppointmentPort updateAppointmentPort;

    public ConveyorFunctionImpl(AppointmentPort appointmentPort, TruckPort truckPort, ConveyorPort conveyorPort, DeliveryEventPort deliveryEvent, UpdateAppointmentPort updateAppointmentPort) {
        this.appointmentPort = appointmentPort;
        this.truckPort = truckPort;
        this.conveyorPort = conveyorPort;
        this.deliveryEvent = deliveryEvent;
        this.updateAppointmentPort = updateAppointmentPort;
    }

    @Override
    public PayloadDeliveryTicket dropOffGoods(String licensePlate) {
        Truck truck = truckPort.findByLicensePlateAndInProgress(licensePlate);
        if (truck == null){
            return null;
        }
        DeliveryAppointment appointment = appointmentPort.getAppointment(truck);
        PayloadDeliveryTicket pdt = new PayloadDeliveryTicket(UUID.randomUUID(), appointment.getMaterialToBeDelivered(), LocalDateTime.now(), appointment.getDesignatedWarehouse());
        conveyorPort.savePDT(pdt);
        appointment.setPayloadDeliveryTicket(pdt);
        updateAppointmentPort.updateAppointment(appointment);
        DeliveryEvent delivery = new DeliveryEvent(UUID.randomUUID(), appointment.getAmountToBeDelivered(), appointment.getDesignatedWarehouse(), LocalDateTime.now());
        try {
            deliveryEvent.publishDelivery(delivery);
        } catch (Exception e) {
            throw new RuntimeException("Error publishing delivery event", e);
        }

        return pdt;
    }
}
