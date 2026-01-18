package com.example.demo.repository;

import com.example.demo.donations.Donation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import com.example.demo.userclasses.*;

public interface DonationRepository extends JpaRepository<Donation, Long> {
    List<Donation> findByRequester(User requester);

}
