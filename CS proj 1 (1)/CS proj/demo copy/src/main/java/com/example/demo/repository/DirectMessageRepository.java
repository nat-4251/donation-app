package com.example.demo.repository;

import com.example.demo.chatfunctions.DirectMessage;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import com.example.demo.userclasses.*;

public interface DirectMessageRepository extends JpaRepository<DirectMessage, Long> {
    List<DirectMessage> findBySender(User sender);
    List<DirectMessage> findByReceiver(User receiver);
}
