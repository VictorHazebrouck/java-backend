package com.openclassrooms.p3.dtos.responses;

import com.openclassrooms.p3.dtos.RentalDto;
import java.util.List;

public record RentalAllResponseDto(List<RentalDto> rentals) {}
