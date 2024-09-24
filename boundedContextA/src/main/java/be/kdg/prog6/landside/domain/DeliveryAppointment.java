package be.kdg.prog6.landside.domain;



import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.UUID;

public class DeliveryAppointment {
    private UUID appointmentId = UUID.randomUUID();
    private Truck truck;
    private String warehouseId;  // Warehouse is referenced by ID
    private LocalDateTime appointmentTime;
    private Timestamp actualArrivalTime;
    private Timestamp departureTime;
    private float truckWeightOnArrival;
    private float netWeightDelivered;


    public UUID getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(UUID appointmentId) {
        this.appointmentId = appointmentId;
    }

    public Truck getTruck() {
        return truck;
    }

    public void setTruck(Truck truck) {
        this.truck = truck;
    }

    public String getWarehouseId() {
        return warehouseId;
    }

    public void setWarehouseId(String warehouseId) {
        this.warehouseId = warehouseId;
    }

    public LocalDateTime getAppointmentTime() {
        return appointmentTime;
    }

    public void setAppointmentTime(LocalDateTime appointmentTime) {
        this.appointmentTime = appointmentTime;
    }

    public Timestamp getActualArrivalTime() {
        return actualArrivalTime;
    }

    public void setActualArrivalTime(Timestamp actualArrivalTime) {
        this.actualArrivalTime = actualArrivalTime;
    }

    public Timestamp getDepartureTime() {
        return departureTime;
    }

    public void setDepartureTime(Timestamp departureTime) {
        this.departureTime = departureTime;
    }

    public float getTruckWeightOnArrival() {
        return truckWeightOnArrival;
    }

    public void setTruckWeightOnArrival(float truckWeightOnArrival) {
        this.truckWeightOnArrival = truckWeightOnArrival;
    }

    public float getNetWeightDelivered() {
        return netWeightDelivered;
    }

    public void setNetWeightDelivered(float netWeightDelivered) {
        this.netWeightDelivered = netWeightDelivered;
    }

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
