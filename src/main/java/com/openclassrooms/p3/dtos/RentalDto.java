package com.openclassrooms.p3.dtos;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record RentalDto(
    Long id,
    String name,
    Integer surface,
    BigDecimal price,
    String picture,
    String description,
    Long owner_id,
    LocalDateTime created_at,
    LocalDateTime updated_at
) {}
