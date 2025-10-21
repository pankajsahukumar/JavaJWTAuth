package com.echoconnect.echoconnect.service.impl;

import com.echoconnect.echoconnect.model.Chat;
import com.echoconnect.echoconnect.repository.ChatRepository;
import com.echoconnect.echoconnect.service.ChatService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChatServiceImpl implements ChatService {
    private final ChatRepository chatRepository;
    public ChatServiceImpl(ChatRepository chatRepository){
        this.chatRepository=chatRepository;
    }
    public List<Chat> getAllChats(){
        return chatRepository.findAll();
    }
}
