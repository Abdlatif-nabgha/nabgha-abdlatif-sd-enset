package com.bank.chatbotservice.dtos;

public record ChatResponse(
        String question,
        String answer
) {
}
