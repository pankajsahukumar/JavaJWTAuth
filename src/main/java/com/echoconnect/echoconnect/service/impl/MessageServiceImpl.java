package com.echoconnect.echoconnect.service.impl;

import com.echoconnect.echoconnect.dto.MessageResponse;
import com.echoconnect.echoconnect.mapper.MessageMapper;
import com.echoconnect.echoconnect.model.Message;
import com.echoconnect.echoconnect.repository.MessageRepository;
import com.echoconnect.echoconnect.service.MessageService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class MessageServiceImpl implements MessageService {

    private  final MessageRepository messageRepository;
    public MessageServiceImpl(MessageRepository messageRepository){
        this.messageRepository=messageRepository;
    }
    @Override
    public List<MessageResponse> getAllMessages() {
        List<Message> messages = messageRepository.findAll();
        return messages.stream()
                .map(MessageMapper::toResponse)
                .collect(Collectors.toList());
    }
}
