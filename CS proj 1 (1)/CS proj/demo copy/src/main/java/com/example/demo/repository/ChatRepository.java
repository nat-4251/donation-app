package com.example.demo.repository;

import com.example.demo.chatfunctions.Chat;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import com.example.demo.userclasses.*;

public interface ChatRepository extends JpaRepository<Chat, Long> {
    List<Chat> findByU1OrU2(Normal u1, Normal u2);

}
