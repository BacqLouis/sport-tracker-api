package com.basespringboot.dto;

import java.time.LocalDate;

public record WorkoutResponse(
        Long id,
        String type,
        LocalDate date,
        Integer durationMinutes,
        Long userId
) {}
