package com.echoconnect.echoconnect.service;

import com.echoconnect.echoconnect.dto.MessageResponse;
import com.echoconnect.echoconnect.model.Message;

import java.util.List;

public interface MessageService {
    List<MessageResponse> getAllMessages();
}
