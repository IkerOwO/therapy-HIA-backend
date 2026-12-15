package com.iker.therapyhiabackend.controllers;

import com.iker.therapyhiabackend.dtos.messageDtos.SaveMessageRequest;
import com.iker.therapyhiabackend.services.MessageService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/message")
@CrossOrigin(origins = "*")
public class MessageController {
    private final MessageService service;

    public MessageController(MessageService service) {
        this.service = service;
    }

    @PostMapping("/insert")
    public ResponseEntity<?> saveMessage(@Valid @RequestBody SaveMessageRequest request) {
        service.saveMessage(request);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteMessage(@PathVariable Long id) {
        service.deleteMessage(id);
        return ResponseEntity.status(HttpStatus.OK).build();
    }
}
