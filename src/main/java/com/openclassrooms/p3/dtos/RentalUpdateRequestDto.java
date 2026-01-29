package com.openclassrooms.p3.dtos;

import java.math.BigDecimal;
import org.springframework.web.multipart.MultipartFile;

public record RentalUpdateRequestDto(
    String name,
    Integer surface,
    BigDecimal price,
    String description,
    MultipartFile image,
    Long owner_id
) {}
