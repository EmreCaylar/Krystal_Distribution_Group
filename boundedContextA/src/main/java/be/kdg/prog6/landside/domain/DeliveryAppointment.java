package be.kdg.prog6.landside.domain;



import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

public class DeliveryAppointment {
    private UUID appointmentId;
    private Truck truck;
    private String warehouseId;  // Warehouse is referenced by ID
    private LocalDateTime appointmentTime;
    private Timestamp actualArrivalTime;
    private Timestamp departureTime;
    private float truckWeightOnArrival;
    private float netWeightDelivered;

    public DeliveryAppointment(UUID appointmentId, Truck truck, String warehouseId, LocalDateTime appointmentTime) {
        this.appointmentId = appointmentId;
        this.truck = truck;
        this.warehouseId = warehouseId;
        this.appointmentTime = appointmentTime;
    }


    public DeliveryAppointment(Truck truck, String warehouseId, LocalDateTime appointmentTime) {
        this.truck = truck;
        this.warehouseId = warehouseId;
        this.appointmentTime = appointmentTime;
    }

    public void recordArrival(Timestamp actualArrivalTime, float truckWeightOnArrival) {
        this.actualArrivalTime = actualArrivalTime;
        this.truckWeightOnArrival = truckWeightOnArrival;
    }

    public void recordDeparture(Timestamp departureTime) {
        this.departureTime = departureTime;
    }

    @Override
    public String toString() {
        return "DeliveryAppointment{" +
                "appointmentId=" + appointmentId +
                ", truck=" + truck +
                ", warehouseId='" + warehouseId + '\'' +
                ", appointmentTime=" + appointmentTime +
                ", actualArrivalTime=" + actualArrivalTime +
                ", departureTime=" + departureTime +
                ", truckWeightOnArrival=" + truckWeightOnArrival +
                ", netWeightDelivered=" + netWeightDelivered +
                '}';
    }
}
