package com.ishaan.aichatbot.controller;

import com.ishaan.aichatbot.dto.ChatRequest;
import com.ishaan.aichatbot.dto.ChatResponse;
import dev.langchain4j.model.chat.ChatLanguageModel;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/v1")
public class ChatController {
    private final ChatLanguageModel chatLanguageModel;
    public ChatController(ChatLanguageModel chatLanguageModel){
        this.chatLanguageModel=chatLanguageModel;
    }
    @PostMapping("/chat")
    public ChatResponse chatContext(@RequestBody ChatRequest request){
        String aiResponse=chatLanguageModel.chat(request.message());
        return new ChatResponse(aiResponse);
    }
}
