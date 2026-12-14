package com.springai.demo.controllers;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/ai")
public class AIController {
    private final ChatClient chatClient;
    AIController(ChatClient.Builder builder){
        chatClient = builder
                .defaultSystem("You are a coach of life. Teach life hacks")
                .build();
    }
    @GetMapping
    public String details(){
        return "This is the ai controller";
    }
    @GetMapping("/ask")
    public String askAi(@RequestParam("q") String userQuery){
        return chatClient
                .prompt()
                .user(userQuery)
                .call()
                .content();
    }
}
