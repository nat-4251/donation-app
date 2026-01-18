package com.example.demo.userclasses;

import com.example.demo.chatfunctions.Chat;
import com.example.demo.donations.Donation;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class BannedUser extends User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // You need an ID here for an entity
    private Long id;

    private int reputation;
    private String password;
    private String username;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Chat> chats = new ArrayList<>();

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Donation> donations = new ArrayList<>();

    public BannedUser() {}

    public BannedUser(int reputation, String password, String username) {
        super(reputation, password, username);
        this.reputation = reputation;
        this.password = password;
        this.username = username;
    }

    @Override
    public void confirmRecieved(User donor) {
        // No reputation change for banned users (empty or implement as needed)
    }

    @Override
    public String getUsername() {
        return username;
    }

    @Override
    public String getPassword() {
        return password;
    }

    @Override
    public int getReputation() {
        return reputation;
    }

    public void wipeChats() {
        chats.clear();
    }
}
