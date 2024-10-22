package be.kdg.prog6.landside.domain;



import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

public class DeliveryAppointment {
    private UUID appointmentId = UUID.randomUUID();
    private Truck truck;
    private int amountToBeDelivered;
    private String materialToBeDelivered;
    private LocalDateTime appointmentTime;
    private LocalDateTime actualArrivalTime;
    private LocalDateTime departureTime;
    private float truckWeightOnArrival;
    private float netWeightDelivered;
    private boolean completed;
    private UUID designatedWarehouse;

    public DeliveryAppointment(UUID appointmentId, Truck truck, int amountToBeDelivered, String materialToBeDelivered, LocalDateTime appointmentTime, LocalDateTime actualArrivalTime, LocalDateTime departureTime, float truckWeightOnArrival, float netWeightDelivered, boolean completed, UUID designatedWarehouse) {
        this.appointmentId = appointmentId;
        this.truck = truck;
        this.amountToBeDelivered = amountToBeDelivered;
        this.materialToBeDelivered = materialToBeDelivered;
        this.appointmentTime = appointmentTime;
        this.actualArrivalTime = actualArrivalTime;
        this.departureTime = departureTime;
        this.truckWeightOnArrival = truckWeightOnArrival;
        this.netWeightDelivered = netWeightDelivered;
        this.completed = completed;
        this.designatedWarehouse = designatedWarehouse;
    }

    public DeliveryAppointment(Truck truck, LocalDateTime appointmentTime, int amountToBeDelivered, String materialToBeDelivered, UUID designatedWarehouse) {
        this.truck = truck;
        this.appointmentTime = appointmentTime;
        this.amountToBeDelivered = amountToBeDelivered;
        this.materialToBeDelivered = materialToBeDelivered;
        this.designatedWarehouse = designatedWarehouse;
    }

    public DeliveryAppointment(UUID appointment, Truck truck, LocalDateTime appointmentTime, Boolean isComplete, UUID designatedWarehouse){
        this.appointmentId = appointment;
        this.truck = truck;
        this.appointmentTime = appointmentTime;
        this.completed = isComplete;
        this.designatedWarehouse = designatedWarehouse;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    public UUID getDesignatedWarehouse() {
        return designatedWarehouse;
    }

    public void setDesignatedWarehouse(UUID designatedWarehouse) {
        this.designatedWarehouse = designatedWarehouse;
    }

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

    public int getAmountToBeDelivered() {
        return amountToBeDelivered;
    }

    public void setAmountToBeDelivered(int amountToBeDelivered) {
        this.amountToBeDelivered = amountToBeDelivered;
    }

    public String getMaterialToBeDelivered() {
        return materialToBeDelivered;
    }

    public void setMaterialToBeDelivered(String materialToBeDelivered) {
        this.materialToBeDelivered = materialToBeDelivered;
    }

    public LocalDateTime getAppointmentTime() {
        return appointmentTime;
    }

    public void setAppointmentTime(LocalDateTime appointmentTime) {
        this.appointmentTime = appointmentTime;
    }

    public LocalDateTime getActualArrivalTime() {
        return actualArrivalTime;
    }

    public void setActualArrivalTime(LocalDateTime actualArrivalTime) {
        this.actualArrivalTime = actualArrivalTime;
    }

    public LocalDateTime getDepartureTime() {
        return departureTime;
    }

    public void setDepartureTime(LocalDateTime departureTime) {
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
        this.appointmentTime = appointmentTime;
    }


    public DeliveryAppointment(Truck truck, String warehouseId, LocalDateTime appointmentTime) {
        this.truck = truck;
        this.appointmentTime = appointmentTime;
    }



    @Override
    public String toString() {
        return "DeliveryAppointment{" +
                "appointmentId=" + appointmentId +
                ", truck=" + truck +
                ", amountToBeDelivered=" + amountToBeDelivered +
                ", materialToBeDelivered='" + materialToBeDelivered + '\'' +
                ", appointmentTime=" + appointmentTime +
                ", actualArrivalTime=" + actualArrivalTime +
                ", departureTime=" + departureTime +
                ", truckWeightOnArrival=" + truckWeightOnArrival +
                ", netWeightDelivered=" + netWeightDelivered +
                '}';
    }

    public void recordArrival(LocalDateTime actualArrivalTime) {
        this.actualArrivalTime = actualArrivalTime;
    }

    public void recordDeparture(LocalDateTime departureTime) {
        this.departureTime = departureTime;
    }

    public Boolean isAllowedToEnter(String licensePLate){
        return Objects.equals(this.truck.getLicensePlate(), licensePLate);
    }
}
