package com.example.demo;

import com.example.demo.dto.SignUpRequest;
import com.example.demo.services.UserService;
import com.example.demo.userclasses.User;
import com.example.demo.dto.LoginRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class DonationController {

    private final UserService userService;

    // Constructor injection — Spring will auto-wire UserService here
    public DonationController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/login")
    public ResponseEntity<User> login(@RequestBody LoginRequest request) {
        System.out.println("Attempting log in for " + request.getUsername());
        User user = userService.login(request.getUsername(), request.getPassword());

        if (user == null) {
            // Return 401 Unauthorized if login failed
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        } else {
            // Return 200 OK with user info if login successful
            return ResponseEntity.ok(user);
        }
    }


    @PostMapping("/signUp")
    public void signUp(@RequestBody SignUpRequest request) {
        System.out.println("Attempting sign up for " + request.getUsername());
        userService.signUp(request.getUsername(), request.getPassword());
    }

    @GetMapping("/test")
    public String test() {
        return "Server is up";
    }
}
