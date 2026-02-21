package com.example.springboot.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.springboot.aiservices.Trainer;

@RestController
public class TrainerController {
    private final Trainer trainer;

    public TrainerController(Trainer trainer) {
        this.trainer = trainer;
    }

    @GetMapping("/chat")
    public String chat(@RequestParam String message) {
        return trainer.chat(message);
    }
}
