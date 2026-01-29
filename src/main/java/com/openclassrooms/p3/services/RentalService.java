package com.openclassrooms.p3.services;

import com.openclassrooms.p3.dtos.RentalUpdateRequestDto;
import com.openclassrooms.p3.entities.Rental;
import com.openclassrooms.p3.repositories.RentalRepository;
import java.time.LocalDateTime;
import java.util.Optional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class RentalService {

    private final RentalRepository rentalRepository;
    private final ImageService imageService;

    public Optional<Rental> getRental(final Long id) {
        return rentalRepository.findById(id);
    }

    public Iterable<Rental> getRentals() {
        return rentalRepository.findAll();
    }

    public void deleteRental(final Long id) {
        rentalRepository.deleteById(id);
    }

    public Rental saveRental(RentalUpdateRequestDto rentalUpdateRequest) {
        LocalDateTime currentTime = LocalDateTime.now();

        String pictureId = imageService.storeImage(rentalUpdateRequest.image());

        Rental rental = new Rental();
        rental.setName(rentalUpdateRequest.name());
        rental.setSurface(rentalUpdateRequest.surface());
        rental.setPrice(rentalUpdateRequest.price());
        rental.setPicture(pictureId);
        rental.setDescription(rentalUpdateRequest.description());
        rental.setOwnerId(rentalUpdateRequest.owner_id());
        rental.setCreatedAt(currentTime);
        rental.setUpdatedAt(currentTime);

        return rentalRepository.save(rental);
    }

    public Rental updateRental(
        Long oldRentalId,
        RentalUpdateRequestDto newRental
    ) {
        LocalDateTime currentTime = LocalDateTime.now();

        String pictureId = imageService.storeImage(newRental.image());

        Rental existingRental = new Rental();
        existingRental.setId(oldRentalId);
        existingRental.setName(newRental.name());
        existingRental.setSurface(newRental.surface());
        existingRental.setPrice(newRental.price());
        existingRental.setPicture(pictureId);
        existingRental.setDescription(newRental.description());
        existingRental.setOwnerId(newRental.owner_id());
        existingRental.setUpdatedAt(currentTime);

        return rentalRepository.save(existingRental);
    }
}
