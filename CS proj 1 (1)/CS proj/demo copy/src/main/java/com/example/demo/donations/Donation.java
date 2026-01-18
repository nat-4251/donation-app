package com.example.demo.donations;

import com.example.demo.userclasses.User;
import jakarta.persistence.*;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)  // Support subclass entity
public class Donation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    protected Long id;

    protected String item;

    @ManyToOne  // Many donations can go to one requester
    @JoinColumn(name = "requester_id")  // The column name in the db
    protected User requester;

    public Donation() {}

    public Donation(String item, User requester) {
        this.item = item;
        this.requester = requester;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public String getItem() {
        return item;
    }

    public void setItem(String item) {
        this.item = item;
    }

    public User getrequester() {
        return requester;
    }

    public void setrequester(User requester) {
        this.requester = requester;
    }

    public void setId(Long id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "Donation{item='" + item + "', requester='" + requester.getUsername() + "'}";
    }
}
