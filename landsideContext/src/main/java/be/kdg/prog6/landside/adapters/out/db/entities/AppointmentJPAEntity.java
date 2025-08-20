package be.kdg.prog6.landside.adapters.out.db.entities;

import be.kdg.prog6.landside.domain.AppointmentStatus;
import jakarta.persistence.*;
import org.hibernate.annotations.JdbcTypeCode;

import java.sql.Types;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(catalog="landside", name = "appointment")
public class AppointmentJPAEntity {
    @Id
    @JdbcTypeCode(Types.VARCHAR)
    @Column(name = "appointment", updatable = false, nullable = false)
    private UUID appointment;

    @ManyToOne
    @JoinColumn(name = "truckLicensePLate", nullable = false)
    private TruckJPAEntity truck;
    private int amountToBeDelivered;
    private String material;
    private LocalDateTime dateTime;
    private LocalDateTime actualArrivalTime;
    private LocalDateTime departureTime;
    private float truckWeightOnArrival;
    private float netWeightDelivered;
    private boolean isCompleted;
    private UUID designatedWarehouse;
    private boolean isOnSite;
    private float weightOnDeparture;
    @Enumerated(EnumType.STRING)
    private AppointmentStatus status;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "PDTId", referencedColumnName = "PDTId")
    private PayloadDeliveryTicketJPAEntity payloadDeliveryTicket;

    public AppointmentJPAEntity(UUID appointmentId, TruckJPAEntity truckJPA, String materialToBeDelivered, int amountToBeDelivered, LocalDateTime appointmentTime, LocalDateTime actualArrivalTime, LocalDateTime departureTime, float truckWeightOnArrival, float netWeightDelivered, boolean completed, UUID designatedWarehouse, boolean onSite, float truckWeightOnDeparture, AppointmentStatus appointmentStatus, PayloadDeliveryTicketJPAEntity payloadDeliveryTicket) {
        this.appointment = appointmentId;
        this.truck = truckJPA;
        this.material = materialToBeDelivered;
        this.amountToBeDelivered = amountToBeDelivered;
        this.dateTime = appointmentTime;
        this.actualArrivalTime = actualArrivalTime;
        this.departureTime = departureTime;
        this.truckWeightOnArrival = truckWeightOnArrival;
        this.netWeightDelivered = netWeightDelivered;
        this.isCompleted = completed;
        this.designatedWarehouse = designatedWarehouse;
        this.isOnSite = onSite;
        this.weightOnDeparture = truckWeightOnDeparture;
        this.status = appointmentStatus;
        this.payloadDeliveryTicket = payloadDeliveryTicket;
    }


    public AppointmentStatus getStatus() {
        return status;
    }

    public void setStatus(AppointmentStatus status) {
        this.status = status;
    }

    public AppointmentJPAEntity(UUID appointment, LocalDateTime dateTime, TruckJPAEntity truck) {
        this.appointment = appointment;
        this.dateTime = dateTime;
        this.truck = truck;
    }

    public AppointmentJPAEntity() {

    }

    public PayloadDeliveryTicketJPAEntity getPayloadDeliveryTicket() {
        return payloadDeliveryTicket;
    }

    public void setPayloadDeliveryTicket(PayloadDeliveryTicketJPAEntity payloadDeliveryTicket) {
        this.payloadDeliveryTicket = payloadDeliveryTicket;
    }

    public AppointmentJPAEntity(UUID appointment, LocalDateTime dateTime, TruckJPAEntity truck, String material, int amount) {
        this.appointment = appointment;
        this.dateTime = dateTime;
        this.truck = truck;
        this.material = material;
        this.amountToBeDelivered = amount;
    }

    public AppointmentJPAEntity(UUID appointment, LocalDateTime dateTime, TruckJPAEntity truck, String material, int amount, UUID designatedWarehouse) {
        this.appointment = appointment;
        this.dateTime = dateTime;
        this.truck = truck;
        this.material = material;
        this.amountToBeDelivered = amount;
        this.designatedWarehouse = designatedWarehouse;
    }

    public AppointmentJPAEntity(UUID appointment, LocalDateTime dateTime, TruckJPAEntity truck, LocalDateTime actualArrivalTime, LocalDateTime departureTime, String material, UUID designatedWarehouse, float truckWeightOnArrival, float netWeightDelivered) {
        this.appointment = appointment;
        this.dateTime = dateTime;
        this.truck = truck;
        this.actualArrivalTime = actualArrivalTime;
        this.departureTime = departureTime;
        this.material = material;
        this.designatedWarehouse = designatedWarehouse;
        this.truckWeightOnArrival = truckWeightOnArrival;
        this.netWeightDelivered = netWeightDelivered;
    }

    public AppointmentJPAEntity(UUID appointmentId, TruckJPAEntity truckJPA, String materialToBeDelivered, int amountToBeDelivered, LocalDateTime appointmentTime, LocalDateTime actualArrivalTime, LocalDateTime departureTime, float truckWeightOnArrival, float netWeightDelivered, boolean completed, UUID designatedWarehouse, boolean isOnSite, float weightOnDeparture) {
        this.appointment = appointmentId;
        this.dateTime = appointmentTime;
        this.amountToBeDelivered = amountToBeDelivered;
        this.truck = truckJPA;
        this.actualArrivalTime = actualArrivalTime;
        this.departureTime = departureTime;
        this.material = materialToBeDelivered;
        this.designatedWarehouse = designatedWarehouse;
        this.truckWeightOnArrival = truckWeightOnArrival;
        this.netWeightDelivered = netWeightDelivered;
        this.isCompleted = completed;
        this.isOnSite = isOnSite;
        this.weightOnDeparture = weightOnDeparture;
    }

    public boolean isOnSite() {
        return isOnSite;
    }

    public void setOnSite(boolean onSite) {
        isOnSite = onSite;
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

    public int getAmountToBeDelivered() {
        return amountToBeDelivered;
    }

    public void setAmountToBeDelivered(int amountToBeDelivered) {
        this.amountToBeDelivered = amountToBeDelivered;
    }

    public void setNetWeightDelivered(float netWeightDelivered) {
        this.netWeightDelivered = netWeightDelivered;
    }

    public UUID getDesignatedWarehouse() {
        return designatedWarehouse;
    }

    public void setDesignatedWarehouse(UUID designatedWarehouse) {
        this.designatedWarehouse = designatedWarehouse;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    public int getAmount() {
        return amountToBeDelivered;
    }

    public void setAmount(int amount) {
        this.amountToBeDelivered = amount;
    }

    public UUID getAppointment() {
        return appointment;
    }

    public void setAppointment(UUID appointment) {
        this.appointment = appointment;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public void setDateTime(LocalDateTime dateTime) {
        this.dateTime = dateTime;
    }

    public TruckJPAEntity getTruck() {
        return truck;
    }

    public void setTruck(TruckJPAEntity truck) {
        this.truck = truck;
    }

    public boolean isCompleted() {
        return isCompleted;
    }

    public void setCompleted(boolean completed) {
        isCompleted = completed;
    }

    public float getWeightOnDeparture() {
        return weightOnDeparture;
    }

    public void setWeightOnDeparture(float weightOnDeparture) {
        this.weightOnDeparture = weightOnDeparture;
    }

    @Override
    public String toString() {
        return "AppointmentJPAEntity{" +
                "appointment=" + appointment +
                ", truck=" + truck +
                ", amountToBeDelivered=" + amountToBeDelivered +
                ", material='" + material + '\'' +
                ", dateTime=" + dateTime +
                ", actualArrivalTime=" + actualArrivalTime +
                ", departureTime=" + departureTime +
                ", truckWeightOnArrival=" + truckWeightOnArrival +
                ", netWeightDelivered=" + netWeightDelivered +
                ", isCompleted=" + isCompleted +
                ", designatedWarehouse=" + designatedWarehouse +
                '}';
    }
}
