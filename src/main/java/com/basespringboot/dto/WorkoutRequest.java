package com.basespringboot.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.LocalDate;

public record WorkoutRequest(
        @NotBlank String type,
        @NotNull LocalDate date,
        @NotNull @Positive Integer durationMinutes,
        @NotNull Long userId
) {}
