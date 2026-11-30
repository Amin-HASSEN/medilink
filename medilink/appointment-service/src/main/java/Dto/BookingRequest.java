package Dto;

import java.time.Instant;

import jakarta.validation.constraints.NotNull;

public record BookingRequest(
        @NotNull Long patientId,
        @NotNull Long doctorId,
        @NotNull Instant slot) {}
