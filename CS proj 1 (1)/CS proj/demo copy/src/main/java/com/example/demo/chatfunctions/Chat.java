package com.example.demo.chatfunctions;

import com.example.demo.manager.AccountManager;
import com.example.demo.userclasses.Normal;
import com.example.demo.userclasses.User;
import jakarta.persistence.*;
import java.util.*;

@Entity
public class Chat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToMany(mappedBy = "chat", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<DirectMessage> content = new ArrayList<>();

    @ManyToOne
    @JoinColumn(name = "user1_id")
    private Normal u1;

    @ManyToOne
    @JoinColumn(name = "user2_id")
    private Normal u2;

    public Chat() {}

    public Chat(Chat c, AccountManager a) {
        this.content = new ArrayList<>(c.content); // safer copy
        this.u1 = c.u1;
        this.u2 = c.u2;
        a.addExistingChat(this);
    }

    public User getOtherUser(User u) {
        if (u1.equals(u)) {
            return u2;
        } else {
            return u1;
        }
    }

    public Chat(ArrayList<DirectMessage> content, Normal u1, Normal u2, AccountManager a) {
        this.content = content;
        this.u1 = u1;
        this.u2 = u2;
        a.addExistingChat(this);
    }

    public Chat(Normal u1, Normal u2, AccountManager a) {
        this.u1 = u1;
        this.u2 = u2;
        a.addExistingChat(this);
    }

    public List<DirectMessage> getContent() {
        return content;
    }

    public void addDM(DirectMessage DM) {
        content.add(DM);
        DM.setChat(this);  // keep bidirectional consistency
    }

    @Override
    public String toString() {
        StringBuilder toReturn = new StringBuilder();
        for (DirectMessage DM : content) {
            toReturn.append(DM).append("\n");
        }
        return toReturn.toString();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Normal getU1() {
        return u1;
    }

    public Normal getU2() {
        return u2;
    }

    public void setContent(List<DirectMessage> content) {
        this.content = content;
    }

    public void setU1(Normal u1) {
        this.u1 = u1;
    }

    public void setU2(Normal u2) {
        this.u2 = u2;
    }
}
