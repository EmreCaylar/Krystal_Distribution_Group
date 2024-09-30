package be.kdg.prog6.landside.adapters.out.db;

import be.kdg.prog6.landside.domain.Truck;
import jakarta.persistence.*;
import org.hibernate.annotations.GenericGenerator;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(catalog="landside", name = "appointment")
public class AppointmentJPAEntity {
    @Id
    @GeneratedValue(generator = "UUID")
    @GenericGenerator(
            name = "UUID",
            strategy = "org.hibernate.id.UUIDGenerator"
    )
    @Column(name = "appointment", updatable = false, nullable = false)
    private UUID appointment;
    private LocalDateTime dateTime;

    @ManyToOne
    @JoinColumn(name = "truckLicensePLate", nullable = false)
    private TruckJPAEntity truck;


    public AppointmentJPAEntity(UUID appointment, LocalDateTime dateTime, TruckJPAEntity truck) {
        this.appointment = appointment;
        this.dateTime = dateTime;
        this.truck = truck;
    }

    public AppointmentJPAEntity() {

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
}
