package com.bank.chatbotservice.controllers;

import com.bank.chatbotservice.dtos.ChatRequest;
import com.bank.chatbotservice.dtos.ChatResponse;
import com.bank.chatbotservice.services.ChatbotAgent;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/chat")
@RequiredArgsConstructor
@Tag(name = "AI Chatbot", description = "Ask the banking assistant questions backed by MCP tools")
public class ChatbotController {

    private final ChatbotAgent chatbotAgent;

    @GetMapping
    @Operation(summary = "Ask the AI chatbot (query param)", description = "Example: Bring me all customers")
    public ChatResponse askGet(
            @Parameter(example = "Bring me all customers")
            @RequestParam String question
    ) {
        return new ChatResponse(question, chatbotAgent.ask(question));
    }

    @PostMapping
    @Operation(summary = "Ask the AI chatbot (JSON body)")
    public ChatResponse askPost(@RequestBody ChatRequest request) {
        return new ChatResponse(request.question(), chatbotAgent.ask(request.question()));
    }

    @GetMapping("/tools")
    @Operation(summary = "List discovered MCP tools", description = "Verify which tools chatbot-service discovered from connected MCP servers")
    public List<Map<String, String>> listTools() {
        return chatbotAgent.listAvailableTools();
    }
}
