package com.echoconnect.echoconnect.mapper;

import com.echoconnect.echoconnect.dto.MessageResponse;
import com.echoconnect.echoconnect.model.Message;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.Collections;
import java.util.Map;

public class MessageMapper {

    private static final ObjectMapper objectMapper = new ObjectMapper();

    public static MessageResponse toResponse(Message message) {
        return MessageResponse.builder()
                .id(message.getId())
                .message(parseJson(message.getMessage()))
                .senderUser(parseJson(message.getSenderId())) // you can adjust if sender_user JSON exists
                .messageOriginType(message.getSenderType())
                .replyMessage(parseJson(message.getReplyMessageId()))
                .replyMessageId(message.getReplyMessageId())
                .messageMetadata(parseJson(message.getMessageMetaData()))
                .readCount(message.getReadCount())
                .deliveryCount(message.getDeliveryCount())
                .erroredCount(message.getErroredCount())
                .errorMessage(message.getErrorMessage())
                .adReferralData(null) // Add field in entity if needed
                .dateCreated(MessageResponse.toIso(message.getCreatedAt()))
                .dateUpdated(MessageResponse.toIso(message.getUpdatedAt()))
                .totalCount(message.getTotalCount())
                .build();
    }

    private static Map<String, Object> parseJson(String json) {
        try {
            if (json == null) return Collections.emptyMap();
            return objectMapper.readValue(json, new TypeReference<Map<String, Object>>() {});
        } catch (Exception e) {
            return Collections.emptyMap();
        }
    }
}
