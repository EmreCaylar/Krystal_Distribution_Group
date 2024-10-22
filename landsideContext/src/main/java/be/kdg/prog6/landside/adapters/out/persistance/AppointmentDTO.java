package be.kdg.prog6.landside.adapters.out.persistance;

import java.time.LocalDateTime;

public record AppointmentDTO(
    String sellerId,
    LocalDateTime appointmentDateTime,
    String licensePlate,
    String material,
    int amount,
    float truckWeightNet,
    float truckWeightGross
){}