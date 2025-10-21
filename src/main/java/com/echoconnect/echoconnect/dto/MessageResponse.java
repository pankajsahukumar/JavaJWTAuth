package com.echoconnect.echoconnect.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class MessageResponse {
    private String id;
    private Map<String, Object> message;
    private Map<String, Object> senderUser;
    private String messageOriginType;
    private Map<String, Object> replyMessage;
    private String replyMessageId;
    private Map<String, Object> messageMetadata;
    private Integer readCount;
    private Integer deliveryCount;
    private String erroredCount;
    private String errorMessage;
    private String adReferralData;
    private String dateCreated;
    private String dateUpdated;
    private String totalCount;

    public static String toIso(LocalDateTime time) {
        return time != null ? time.format(DateTimeFormatter.ISO_DATE_TIME) : null;
    }
}
