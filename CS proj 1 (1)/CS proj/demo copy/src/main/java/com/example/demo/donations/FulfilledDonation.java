package com.example.demo.donations;

import com.example.demo.chatfunctions.Chat;
import com.example.demo.userclasses.Normal;
import com.example.demo.userclasses.User;
import jakarta.persistence.*;

@Entity
public class FulfilledDonation extends Donation {

    @ManyToOne
    @JoinColumn(name = "donor_id")
    private User donor;

    @ManyToOne
    @JoinColumn(name = "chat_id")
    private Chat chat;

    public FulfilledDonation() {}

    public FulfilledDonation(String item, Normal requester, Normal donor, Chat chat) {
        super(item, requester);
        this.donor = donor;
        this.chat = chat;
    }

    public FulfilledDonation(Donation donation, Normal donor, Chat chat) {
        super(donation.getItem(), donation.getrequester());
        this.donor = donor;
        this.chat = chat;
    }

    // Getters and Setters

    public User getDonor() {
        return donor;
    }

    public void setDonor(User donor) {
        this.donor = donor;
    }

    public Chat getChat() {
        return chat;
    }

    public void setChat(Chat chat) {
        this.chat = chat;
    }

    @Override
    public String toString() {
        return "FulfilledDonation{item='" + getItem() + "', requester='" + getrequester().getUsername() +
                "', donor='" + (donor != null ? donor.getUsername() : "null") + "'}";
    }
}
