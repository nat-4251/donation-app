package com.example.demo.userclasses;

import com.example.demo.manager.AccountManager;
import jakarta.persistence.Entity;

@Entity
public class Owner extends Admin {

    public Owner() {
        super();
    }

    public Owner(int reputation, String password, String username) {
        super(reputation, password, username);
    }

    public void stripPos(Admin a, AccountManager accountManager) {
        accountManager.stripPos(a);
    }
}
