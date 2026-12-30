package com.example.mcpclient.controller;

import lombok.AllArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import static org.springframework.ai.chat.memory.ChatMemory.CONVERSATION_ID;

@RestController
@RequestMapping("api")
@AllArgsConstructor(onConstructor = @__(@Autowired))
public class ChatController {

    private final ChatClient chatClient;

    @GetMapping("/chat")
    public ResponseEntity<String> helpDesk(@RequestHeader("userId") String userId,
                                           @RequestParam("message") String message) {
        String answer = chatClient.prompt()
                .system(s -> s.text("""
                                The current user's userId is {userId}.
                                Always use this userId when calling tools that need a userId.
                                Never ask the user for their userId.
                                """)
                        .param("userId", userId))
                .advisors(a -> a.param(CONVERSATION_ID, userId))
                .user(message)
                .call().content();
        return ResponseEntity.ok(answer);
    }
}
