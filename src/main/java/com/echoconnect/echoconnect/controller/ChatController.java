package com.echoconnect.echoconnect.controller;

import com.echoconnect.echoconnect.model.Chat;
import com.echoconnect.echoconnect.service.ChatService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api/chats")
public class ChatController {
    private final ChatService chatService;
    public ChatController(ChatService chatService){
        this.chatService=chatService;
    }

    @GetMapping
    public List<Chat> getAllChats(){
        return chatService.getAllChats();
    }
}
