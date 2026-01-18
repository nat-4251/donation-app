package com.example.demo.services;

import com.example.demo.manager.AccountManager;
import com.example.demo.repository.AdminRepository;
import com.example.demo.repository.BannedUserRepository;
import com.example.demo.repository.NormalRepository;
import com.example.demo.repository.UserRepository;
import com.example.demo.userclasses.Normal;
import com.example.demo.userclasses.User;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepo;
    private final AccountManager manager;
    private final NormalRepository normalRepo;
    private final BannedUserRepository bannedUserRepo;
    private final AdminRepository adminRepository;

    // Constructor injection of all dependencies, including AccountManager
    public UserService(UserRepository userRepo,
                       NormalRepository normalRepository,
                       BannedUserRepository bannedUserRepository,
                       AdminRepository adminRepository,
                       AccountManager manager) {
        this.userRepo = userRepo;
        this.normalRepo = normalRepository;
        this.bannedUserRepo = bannedUserRepository;
        this.adminRepository = adminRepository;
        this.manager = manager;  // <--- assign manager here
    }

    public User login(String username, String password) {
        return manager.handleLogin(username, password);
    }

    public void signUp(String username, String password) {
        Normal newUser = new Normal(0, password, username);
        userRepo.save(newUser);
        normalRepo.save(newUser);
        List<User> list = userRepo.findAll();
        for (Object user: list) {
            System.out.println(user);
        }
    }
}
