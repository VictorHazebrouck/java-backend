package com.openclassrooms.p3.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record MessageRequestDto(
    @NotNull(message = "The rental ID cannot be null") Long rental_id,
    @NotBlank(message = "The message cannot be blank or null") String message
) {}
