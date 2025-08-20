package be.kdg.prog6.warehousing.adapters.in.dto;

import java.time.LocalDateTime;

public record ActivityDto(String action, double amount, LocalDateTime dateTime) { }
