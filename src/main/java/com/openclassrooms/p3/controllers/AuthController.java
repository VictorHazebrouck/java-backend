package com.openclassrooms.p3.controllers;

import com.openclassrooms.p3.dtos.AuthLoginDto;
import com.openclassrooms.p3.dtos.AuthRegisterDto;
import com.openclassrooms.p3.dtos.UserDto;
import com.openclassrooms.p3.dtos.responses.AuthResponseDto;
import com.openclassrooms.p3.entities.User;
import com.openclassrooms.p3.services.AuthenticationService;
import com.openclassrooms.p3.services.JwtService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@CrossOrigin("*")
@AllArgsConstructor
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final JwtService jwtService;
    private final AuthenticationService authenticationService;

    @PostMapping("/register")
    public ResponseEntity<AuthResponseDto> register(
        @RequestBody AuthRegisterDto authRegisterDto
    ) {
        User registeredUser = authenticationService.signup(authRegisterDto);

        String jwtToken = jwtService.generateToken(registeredUser);
        AuthResponseDto registerResponse = new AuthResponseDto(jwtToken);

        return ResponseEntity.ok(registerResponse);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDto> authenticate(
        @RequestBody AuthLoginDto authLoginDto
    ) {
        User authenticatedUser = authenticationService.authenticate(
            authLoginDto
        );

        String jwtToken = jwtService.generateToken(authenticatedUser);
        AuthResponseDto loginResponse = new AuthResponseDto(jwtToken);

        return ResponseEntity.ok(loginResponse);
    }

    @GetMapping("/me")
    public ResponseEntity<UserDto> authenticatedUser() {
        User currentUser = authenticationService.getCurrentUser();

        UserDto userResponse = new UserDto(
            currentUser.getId(),
            currentUser.getName(),
            currentUser.getEmail(),
            currentUser.getCreatedAt().toString(),
            currentUser.getUpdatedAt().toString()
        );

        return ResponseEntity.ok(userResponse);
    }
}
