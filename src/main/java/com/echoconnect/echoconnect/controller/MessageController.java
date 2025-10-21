package com.echoconnect.echoconnect.controller;

import com.echoconnect.echoconnect.dto.MessageResponse;
import com.echoconnect.echoconnect.model.Message;
import com.echoconnect.echoconnect.service.MessageService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api/messages")
public class MessageController {
    private final MessageService messageService;
    public MessageController(MessageService messageService){
        this.messageService=messageService;
    }
    @GetMapping
    public List<MessageResponse> getAllMessages(){
        return messageService.getAllMessages();
    }
}
