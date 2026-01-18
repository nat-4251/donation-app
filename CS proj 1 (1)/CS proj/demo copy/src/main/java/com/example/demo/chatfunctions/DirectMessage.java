package com.example.demo.chatfunctions;

import com.example.demo.userclasses.User;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity  // Saves this class in a table
public class DirectMessage {

    @Id  // gens an id
    @GeneratedValue(strategy = GenerationType.IDENTITY) //Automatically generates the ID
    private Long id;

    private String message;

    @ManyToOne  // Many messages can be from the same sender
    @JoinColumn(name = "sender_id")  // This column will store the sender's ID
    private User sender;

    @ManyToOne  // Many messages can go to the same receiver
    @JoinColumn(name = "receiver_id")  // This column will store the receiver's ID
    private User receiver;

    private LocalDateTime time;  //  When the message was sent

    @ManyToOne  // Many messages can be in one chat
    @JoinColumn(name = "chat_id")  // This column will store which chat this message belongs to
    private Chat chat;

    public DirectMessage() {}  // JPA needs this

    public DirectMessage(String message, User sender, User receiver, LocalDateTime time, Chat chat) {
        this.message = message;
        this.sender = sender;
        this.receiver = receiver;
        this.time = time;
        this.chat = chat;
    }

    @Override
    public String toString() {
        return "[" + time + "] " + sender.getUsername() + ": " + message;
    }

    // ALL getters/setters

    public Long getId() {
        return id;
    }

    public String getMessage() {
        return message;
    }

    public LocalDateTime getTime() {
        return time;
    }

    public User getReceiver() {
        return receiver;
    }

    public Chat getChat() {
        return chat;
    }

    public User getSender() {
        return sender;
    }

    public void setChat(Chat chat) {
        this.chat = chat;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setReceiver(User receiver) {
        this.receiver = receiver;
    }

    public void setSender(User sender) {
        this.sender = sender;
    }

    public void setTime(LocalDateTime time) {
        this.time = time;
    }

}
