package com.example.demo.repository;

import com.example.demo.userclasses.Normal;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface NormalRepository extends JpaRepository<Normal, Long> { //User and long here means the type of entity (User) and the ID type (long)
    Optional<Normal> findByUsernameAndPassword(String username, String password);
}
