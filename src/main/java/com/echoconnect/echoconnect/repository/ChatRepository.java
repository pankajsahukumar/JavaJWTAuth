package com.echoconnect.echoconnect.repository;

import com.echoconnect.echoconnect.model.Chat;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChatRepository extends JpaRepository<Chat,String> {
}
