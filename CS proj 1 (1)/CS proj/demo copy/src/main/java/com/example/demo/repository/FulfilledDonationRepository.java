package com.example.demo.repository;

import com.example.demo.donations.*;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import com.example.demo.userclasses.*;

public interface FulfilledDonationRepository extends JpaRepository<FulfilledDonation, Long> {
    List<FulfilledDonation> findByRequester(User requester);;

}
