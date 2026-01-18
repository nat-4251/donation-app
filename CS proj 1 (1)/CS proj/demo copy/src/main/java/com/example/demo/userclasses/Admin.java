package com.example.demo.userclasses;

import com.example.demo.manager.AccountManager;
import jakarta.persistence.Entity;

@Entity
public class Admin extends Normal {

    public Admin() {
        super();
    }

    public Admin(int reputation, String password, String username) {
        super(reputation, password, username);
    }

}
