package com.example.springboot.config;

import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.example.springboot.aiservices.Trainer;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.observability.api.listener.AiServiceCompletedListener;
import dev.langchain4j.service.AiServices;

@Configuration
public class AiServiceConfig {

    @Bean
    public Trainer trainer(ChatModel chatModel, List<AiServiceCompletedListener> aiServiceListeners) {
        return AiServices.builder(Trainer.class)
                .chatModel(chatModel)
                .registerListeners(aiServiceListeners)
                .build();
    }
}
