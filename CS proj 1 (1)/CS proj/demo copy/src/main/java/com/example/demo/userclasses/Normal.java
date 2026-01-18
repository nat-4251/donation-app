package com.example.demo.userclasses;

import com.example.demo.otherinterfaces.Messagable;
import com.example.demo.repository.ChatRepository;
import jakarta.persistence.Entity;
import jakarta.persistence.Transient;
import org.springframework.beans.factory.annotation.Autowired;

@Entity
public class Normal extends User implements Messagable {

    @Transient// prevents JPA from trying to persist the repository
    @Autowired
    private ChatRepository chats;

    public Normal() {
        super();
    }

    public Normal(int reputation, String password, String username) {
        super(reputation, password, username);
    }

    public void donate(User recipient) {
        System.out.println("Normal user " + getUsername() + " wants to donate to " + recipient.getUsername());
    }

    public void receive(User donor) {
        System.out.println("Normal user " + getUsername() + " received from " + donor.getUsername());
    }

    @Override
    public void confirmRecieved(User donor) {
        int rep = donor.getReputation() + 10;
        donor.setReputation(rep);
        System.out.println("Donation confirmed from " + donor.getUsername() + ". Increasing reputation.");
    }

    @Override
    public String getUsername() {
        return super.username;
    }

    @Override
    public String getPassword() {
        return super.password;
    }

    @Override
    public int getReputation() {
        return super.reputation;
    }

    @Override
    public ChatRepository getChats() {
        return chats;
    }
}
