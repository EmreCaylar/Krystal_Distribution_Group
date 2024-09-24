package be.kdg.prog6.landside.adapters.out.db;

import jakarta.persistence.*;
import org.hibernate.annotations.GenericGenerator;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(schema="app_db", name = "appointment")
public class AppointmentJPAEntity {
    @Id
    @GeneratedValue(generator = "UUID")
    @GenericGenerator(
            name = "UUID",
            strategy = "org.hibernate.id.UUIDGenerator"
    )
    @Column(name = "appointment", updatable = false, nullable = false)
    UUID appointment;
    LocalDateTime dateTime;


    public AppointmentJPAEntity(UUID appointment, LocalDateTime dateTime) {
        this.appointment = appointment;
        this.dateTime = dateTime;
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
