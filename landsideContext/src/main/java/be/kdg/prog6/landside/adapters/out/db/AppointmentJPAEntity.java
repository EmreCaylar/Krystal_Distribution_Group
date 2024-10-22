package be.kdg.prog6.landside.adapters.out.db;

import be.kdg.prog6.landside.domain.Truck;
import jakarta.persistence.*;
import org.hibernate.annotations.GenericGenerator;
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
    private LocalDateTime dateTime;

    @ManyToOne
    @JoinColumn(name = "truckLicensePLate", nullable = false)
    private TruckJPAEntity truck;

    private boolean isCompleted;

    private String material;

    private int amount;

    private UUID designatedWarehouse;

    private LocalDateTime actualArrivalTime;
    private LocalDateTime departureTime;
    private float truckWeightOnArrival;
    private float netWeightDelivered;
    private boolean completed;


    public AppointmentJPAEntity(UUID appointment, LocalDateTime dateTime, TruckJPAEntity truck) {
        this.appointment = appointment;
        this.dateTime = dateTime;
        this.truck = truck;
    }

    public AppointmentJPAEntity() {

    }

    public AppointmentJPAEntity(UUID appointment, LocalDateTime dateTime, TruckJPAEntity truck, String material, int amount) {
        this.appointment = appointment;
        this.dateTime = dateTime;
        this.truck = truck;
        this.material = material;
        this.amount = amount;
    }

    public AppointmentJPAEntity(UUID appointment, LocalDateTime dateTime, TruckJPAEntity truck, String material, int amount, UUID designatedWarehouse) {
        this.appointment = appointment;
        this.dateTime = dateTime;
        this.truck = truck;
        this.material = material;
        this.amount = amount;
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
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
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

    @Override
    public String toString() {
        return "AppointmentJPAEntity{" +
                "appointment=" + appointment +
                ", dateTime=" + dateTime +
                ", truck=" + truck +
                ", isCompleted=" + isCompleted +
                '}';
    }
}
