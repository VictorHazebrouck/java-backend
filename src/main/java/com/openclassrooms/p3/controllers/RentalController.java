package com.openclassrooms.p3.controllers;

import com.openclassrooms.p3.dtos.*;
import com.openclassrooms.p3.dtos.responses.*;
import com.openclassrooms.p3.entities.*;
import com.openclassrooms.p3.services.*;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@CrossOrigin("*")
@AllArgsConstructor
@RestController
@RequestMapping("/api/rentals")
public class RentalController {

    private final RentalService rentalService;
    private final AuthenticationService authenticationService;

    @GetMapping("")
    public ResponseEntity<RentalAllResponseDto> getRentals() {
        Iterable<Rental> allRentals = rentalService.getRentals();
        List<RentalDto> allRentalsToDto = new ArrayList<RentalDto>();

        for (Rental rental : allRentals) {
            RentalDto dto = new RentalDto(
                rental.getId(),
                rental.getName(),
                rental.getSurface(),
                rental.getPrice(),
                "/api/images/" + rental.getPicture(),
                rental.getDescription(),
                rental.getOwnerId(),
                rental.getCreatedAt(),
                rental.getUpdatedAt()
            );
            allRentalsToDto.addLast(dto);
        }

        RentalAllResponseDto rentalAllResponse = new RentalAllResponseDto(
            allRentalsToDto
        );

        return ResponseEntity.status(HttpStatus.OK).body(rentalAllResponse);
    }

    @GetMapping("/{id}")
    public ResponseEntity<RentalDto> getRental(@PathVariable final Long id) {
        Optional<Rental> rental = rentalService.getRental(id);
        RentalDto rentalDto = new RentalDto(
            rental.get().getId(),
            rental.get().getName(),
            rental.get().getSurface(),
            rental.get().getPrice(),
            "/api/images/" + rental.get().getPicture(),
            rental.get().getDescription(),
            rental.get().getOwnerId(),
            rental.get().getCreatedAt(),
            rental.get().getUpdatedAt()
        );
        return ResponseEntity.status(HttpStatus.OK).body(rentalDto);
    }

    @PostMapping(path = "", consumes = { "multipart/form-data" })
    public ResponseEntity<MessageResponseDto> addRental(
        @RequestParam("name") String name,
        @RequestParam("surface") Integer surface,
        @RequestParam("price") BigDecimal price,
        @RequestParam("description") String description,
        @RequestPart("picture") MultipartFile picture
    ) {
        User user = authenticationService.getCurrentUser();

        RentalUpdateRequestDto request = new RentalUpdateRequestDto(
            name,
            surface,
            price,
            description,
            picture,
            user.getId()
        );

        rentalService.saveRental(request);
        MessageResponseDto messageResponse = new MessageResponseDto("Success!");
        return ResponseEntity.status(HttpStatus.CREATED).body(messageResponse);
    }

    @PutMapping("/{id}")
    public ResponseEntity<MessageResponseDto> updateRental(
        @PathVariable final Long id,
        @RequestParam("name") String name,
        @RequestParam("surface") Integer surface,
        @RequestParam("price") BigDecimal price,
        @RequestParam("description") String description,
        @RequestParam("picture") MultipartFile picture
    ) {
        User user = authenticationService.getCurrentUser();

        RentalUpdateRequestDto request = new RentalUpdateRequestDto(
            name,
            surface,
            price,
            description,
            picture,
            user.getId()
        );

        rentalService.updateRental(id, request);
        MessageResponseDto messageResponse = new MessageResponseDto("Success!");
        return ResponseEntity.status(HttpStatus.CREATED).body(messageResponse);
    }
}
