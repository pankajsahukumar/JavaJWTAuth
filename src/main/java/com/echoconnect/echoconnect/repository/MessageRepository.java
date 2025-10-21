package com.echoconnect.echoconnect.repository;

import com.echoconnect.echoconnect.model.Message;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MessageRepository extends JpaRepository<Message,String> {
}
