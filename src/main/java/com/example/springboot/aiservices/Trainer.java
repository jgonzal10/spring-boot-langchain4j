package com.example.springboot.aiservices;

import dev.langchain4j.service.SystemMessage;

public interface Trainer {
    @SystemMessage("You are a soccer Trainer")
    String chat(String userMessage);
}
