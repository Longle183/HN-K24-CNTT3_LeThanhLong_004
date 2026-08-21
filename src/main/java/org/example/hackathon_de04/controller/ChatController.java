package org.example.hackathon_de04.controller;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/chat")
@RequiredArgsConstructor
public class ChatController {

    private final ChatClient chatClient;

    @PostMapping
    public ResponseEntity<Map<String, String>> chat(@RequestBody ChatRequest request) {
        String conversationId = request.getConversationId() != null ? request.getConversationId() : "default";
        String userPrompt = request.getMessage() != null ? request.getMessage() : "";

        String response = chatClient.prompt()
                .user(userPrompt)
                .advisors(a -> a.param("chat_memory_conversation_id", conversationId))
                .call()
                .content();

        return ResponseEntity.ok(Map.of(
                "conversationId", conversationId,
                "response", response != null ? response : ""
        ));
    }

    @GetMapping
    public ResponseEntity<Map<String, String>> chatGet(
            @RequestParam("message") String message,
            @RequestParam(value = "conversationId", defaultValue = "default") String conversationId) {

        String response = chatClient.prompt()
                .user(message)
                .advisors(a -> a.param("chat_memory_conversation_id", conversationId))
                .call()
                .content();

        return ResponseEntity.ok(Map.of(
                "conversationId", conversationId,
                "response", response != null ? response : ""
        ));
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ChatRequest {
        private String message;
        private String conversationId;
    }
}

