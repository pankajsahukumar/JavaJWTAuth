package com.echoconnect.echoconnect.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "messages")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Message {
    @Id
    private String Id;

//    @ManyToOne(fetch = FetchType.EAGER)
//    @JoinColumn(name = "chat_id", nullable = false)
//    private Chat chat_id;
    @Column(name = "chat_id")
    private String chatId;

    @Column(name = "message")
    private String message;


    @Column(name = "sender_type")
    private String senderType;


    @Column(name = "sender_id")
    private String senderId;

    @Column(name = "reply_message_id")
    private String replyMessageId;

    @Column(name = "message_metadata")
    private String messageMetaData;

    @Column(name = "read_count")
    private Integer readCount;

    @Column(name = "delivery_count")
    private Integer deliveryCount;

    @Column(name = "errored_count")
    private String erroredCount;

    @Column(name = "status")
    private String status;

    @Column(name = "error_message")
    private String errorMessage;

    @Column(name = "wamid")
    private String wamid;


    @Column(name = "status_timestamp")
    private String statusTimestamp;

    @Column(name = "total_count")
    private String totalCount;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    // Auto-set timestamps
    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }


}
