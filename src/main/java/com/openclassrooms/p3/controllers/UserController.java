package com.openclassrooms.p3.controllers;

import com.openclassrooms.p3.dtos.*;
import com.openclassrooms.p3.entities.*;
import com.openclassrooms.p3.repositories.*;
import java.util.Optional;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin("*")
@AllArgsConstructor
@RestController
@RequestMapping("/api/user")
public class UserController {

    private final UserRepository userRepository; // service

    @GetMapping("/{id}")
    public ResponseEntity<UserDto> getUser(@PathVariable final Long id) {
        Optional<User> user = userRepository.findById(id.intValue());

        UserDto userResponse = new UserDto(
            user.get().getId(),
            user.get().getName(),
            user.get().getEmail(),
            user.get().getCreatedAt().toString(),
            user.get().getUpdatedAt().toString()
        );

        return ResponseEntity.status(HttpStatus.OK).body(userResponse);
    }
}
