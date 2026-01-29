package com.openclassrooms.p3.controllers;

import com.openclassrooms.p3.dtos.*;
import com.openclassrooms.p3.dtos.responses.*;
import com.openclassrooms.p3.entities.*;
import com.openclassrooms.p3.services.*;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin("*")
@AllArgsConstructor
@RestController
@RequestMapping("/api/messages")
public class MessageController {

    private AuthenticationService authenticationService;
    private MessageService messageService;

    @PostMapping("")
    public ResponseEntity<MessageResponseDto> postMessage(
        @RequestBody MessageRequestDto request
    ) {
        User user = authenticationService.getCurrentUser();

        messageService.saveMessage(user.getId(), request);

        MessageResponseDto response = new MessageResponseDto(
            "Successfully created a new message!"
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
