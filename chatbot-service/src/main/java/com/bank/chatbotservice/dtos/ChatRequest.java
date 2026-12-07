package com.bank.chatbotservice.dtos;

import io.swagger.v3.oas.annotations.media.Schema;

public record ChatRequest(
        @Schema(example = "Bring me all customers")
        String question
) {
}
