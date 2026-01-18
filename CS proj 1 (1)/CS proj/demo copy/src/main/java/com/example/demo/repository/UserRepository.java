package com.example.demo.repository;

import com.example.demo.userclasses.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> { //User and long here means the type of entity (User) and the ID type (long)
    Optional<User> findByUsernameAndPassword(String username, String password);
}
