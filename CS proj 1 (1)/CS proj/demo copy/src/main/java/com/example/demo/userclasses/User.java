package com.example.demo.userclasses;

import jakarta.persistence.*;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
@Table(name= "app_user")
public abstract class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    protected Long id;

    protected int reputation;
    protected String password;
    protected String username;

    public User() {
    }

    public User(int reputation, String password, String username) {
        this.reputation = reputation;
        this.password = password;
        this.username = username;
    }

    public abstract void confirmRecieved(User donor);

    public abstract String getUsername();

    public abstract String getPassword();

    public abstract int getReputation();

    public Long getId() {
        return id;
    }

    public void setReputation(int reputation) {
        this.reputation = reputation;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setId(Long id) {
        this.id = id;
    }
    public String toString() {
        return "Username: " + username + ", Password: " + password + "\n";
    }
}
