package com.example.demo.repository;

import com.example.demo.userclasses.BannedUser;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface BannedUserRepository extends JpaRepository<BannedUser, Long> { //User and long here means the type of entity (User) and the ID type (long)
    Optional<BannedUser> findByUsernameAndPassword(String username, String password);
}
