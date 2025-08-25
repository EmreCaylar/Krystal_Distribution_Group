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
    private boolean isOnSite = false;
    private float truckWeightOnDeparture;
    private AppointmentStatus appointmentStatus;
    private PayloadDeliveryTicket payloadDeliveryTicket;

    public DeliveryAppointment(UUID appointmentId, Truck truck, int amountToBeDelivered, String materialToBeDelivered, LocalDateTime appointmentTime, LocalDateTime actualArrivalTime, LocalDateTime departureTime, float truckWeightOnArrival, float netWeightDelivered, boolean completed, UUID designatedWarehouse, boolean isOnSite, float weightOnDeparture, AppointmentStatus appointmentStatus, PayloadDeliveryTicket payloadDeliveryTicket) {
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
        this.isOnSite = isOnSite;
        this.truckWeightOnDeparture = weightOnDeparture;
        this.appointmentStatus = appointmentStatus;
        this.payloadDeliveryTicket = payloadDeliveryTicket;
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

    public DeliveryAppointment(LocalDateTime localDateTime, int amount, String material, AppointmentStatus appointmentStatus) {
        this.appointmentTime = localDateTime;
        this.amountToBeDelivered = amount;
        this.materialToBeDelivered = material;
        this.appointmentStatus = appointmentStatus;
    }

    public DeliveryAppointment(Truck truck, LocalDateTime localDateTime, int amount, String material, AppointmentStatus appointmentStatus) {
        this.truck = truck;
        this.appointmentTime = localDateTime;
        this.amountToBeDelivered = amount;
        this.materialToBeDelivered = material;
        this.appointmentStatus = appointmentStatus;
    }

    public PayloadDeliveryTicket getPayloadDeliveryTicket() {
        return payloadDeliveryTicket;
    }

    public void setPayloadDeliveryTicket(PayloadDeliveryTicket payloadDeliveryTicket) {
        this.payloadDeliveryTicket = payloadDeliveryTicket;
    }

    public AppointmentStatus getAppointmentStatus() {
        return appointmentStatus;
    }

    public void setAppointmentStatus(AppointmentStatus appointmentStatus) {
        this.appointmentStatus = appointmentStatus;
    }

    public boolean isOnSite() {
        return isOnSite;
    }

    public void setOnSite(boolean onSite) {
        isOnSite = onSite;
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

    public float getTruckWeightOnDeparture() {
        return truckWeightOnDeparture;
    }

    public void setTruckWeightOnDeparture(float truckWeightOnDeparture) {
        this.truckWeightOnDeparture = truckWeightOnDeparture;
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


    public DeliveryAppointment(Truck truck, LocalDateTime appointmentTime) {
        this.truck = truck;
        this.appointmentTime = appointmentTime;
        this.appointmentStatus = AppointmentStatus.CONFIRMED;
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
        this.isOnSite = true;
    }

    public void recordDeparture(LocalDateTime departureTime) {
        this.departureTime = departureTime;
        this.isOnSite = false;
        this.completed = true;
    }

    public Boolean isAllowedToEnter(String licensePLate){
        return Objects.equals(this.truck.getLicensePlate(), licensePLate);
    }

    public void setWeight(float weight){
        this.truckWeightOnArrival = weight;
    }

    public void setRejected(){
        this.appointmentStatus = AppointmentStatus.REJECTED;
    }
    public void setConfirmed(){
        this.appointmentStatus = AppointmentStatus.CONFIRMED;
    }

    public boolean isConfirmed(){
        return this.appointmentStatus == AppointmentStatus.CONFIRMED;
    }

    public boolean weightChecksOnIn(){
        return truck.getGrossWeight() == truckWeightOnArrival;
    }

    public boolean weightChecksOnOut(){
        return amountToBeDelivered == netWeightDelivered && truckWeightOnArrival - truckWeightOnDeparture == netWeightDelivered;
    }

    public void weightOut(float weight){
        this.truckWeightOnDeparture = weight;
        this.completed = true;
        this.isOnSite = false;
        this.departureTime = LocalDateTime.now();
        this.netWeightDelivered = this.getTruckWeightOnArrival() - weight;
    }

    public void weighIn(float weight){
        this.truckWeightOnArrival = weight;
    }

    public void addPdt(PayloadDeliveryTicket pdt){
        this.payloadDeliveryTicket = pdt;
    }

    public void reject() {
        if (appointmentStatus == AppointmentStatus.CONFIRMED) {
            throw new IllegalStateException("Cannot reject a confirmed appointment.");
        }
        this.appointmentStatus = AppointmentStatus.REJECTED;
    }

    public void confirm(UUID warehouseId) {
        if (appointmentStatus != AppointmentStatus.PENDING) {
            throw new IllegalStateException("Only pending appointments can be confirmed.");
        }
        this.appointmentStatus = AppointmentStatus.CONFIRMED;
        this.designatedWarehouse = warehouseId;
    }


}
