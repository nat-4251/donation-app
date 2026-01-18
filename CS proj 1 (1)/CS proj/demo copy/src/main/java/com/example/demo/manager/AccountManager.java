package com.example.demo.manager;

import com.example.demo.chatfunctions.Chat;
import com.example.demo.donations.Donation;
import com.example.demo.donations.FulfilledDonation;
import com.example.demo.repository.*;
import com.example.demo.userclasses.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import java.util.Optional;

@Service
public class AccountManager {

    @Autowired
    private NormalRepository normalUserRepository;

    @Autowired
    private BannedUserRepository bannedUserRepository;

    @Autowired
    private AdminRepository adminRepository;

    @Autowired
    private ChatRepository chatRepository;

    @Autowired
    private DonationRepository donationRepository;

    @Autowired
    private FulfilledDonationRepository fulfilledDonationRepository;

    private Owner owner;

    // @PostConstruct runs after dependency injection is done and bean is ready
    @PostConstruct
    public void initializeOwner() {
        // Check if owner already exists in DB, if not create one
        Optional<Owner> existingOwner = adminRepository.findAll().stream()
                .filter(user -> user instanceof Owner)
                .map(user -> (Owner) user)
                .findFirst();

        if (existingOwner.isPresent()) {
            owner = existingOwner.get();
        } else {
            owner = new Owner(1000, "1234", "Owner"); // High reputation for owner
            adminRepository.save(owner);
        }
    }

    public void createAccount(String username, String password) {
        Normal normalUser = new Normal(0, password, username);
        normalUserRepository.save(normalUser);
    }

    public void addExistingChat(Chat chat) {
        // Use the repositories to save the chat and update users
        chatRepository.save(chat);
    }

    public void removeChat(Normal u1, Normal u2, Chat c) {
        // Ideally, remove chat from user chat lists as well if you manage them
        chatRepository.delete(c);
    }

    public void fufillDonation(Donation d, Normal donor) {
        donationRepository.delete(d);
        Chat c = new Chat();
        addExistingChat(c);
        fulfilledDonationRepository.save(new FulfilledDonation(d, donor, c));
    }

    public void stripPos(Admin admin) {
        adminRepository.delete(admin);
        Normal normalUser = new Normal(admin.getReputation(), admin.getPassword(), admin.getUsername());
        normalUserRepository.save(normalUser);
    }

    public void handleBan(Normal normalUser) {
        normalUserRepository.delete(normalUser);
        BannedUser bannedUser = new BannedUser(normalUser.getReputation(), normalUser.getPassword(), normalUser.getUsername());
        bannedUserRepository.save(bannedUser);
        // TODO: Implement chat deletion or transfer logic here
    }

    public User handleLogin(String username, String password) {
        if (owner != null && owner.getUsername().equals(username) && owner.getPassword().equals(password)) {
            return owner;
        }

        Optional<Admin> admin = adminRepository.findAll().stream()
                .filter(a -> a.getUsername().equals(username) && a.getPassword().equals(password))
                .findFirst();
        if (admin.isPresent()) return admin.get();

        Optional<Normal> normal = normalUserRepository.findAll().stream()
                .filter(n -> n.getUsername().equals(username) && n.getPassword().equals(password))
                .findFirst();
        if (normal.isPresent()) return normal.get();

        Optional<BannedUser> banned = bannedUserRepository.findAll().stream()
                .filter(b -> b.getUsername().equals(username) && b.getPassword().equals(password))
                .findFirst();
        if (banned.isPresent()) return banned.get();

        return null;
    }

    // Getters and setters omitted for brevity, add if you really need them


public AdminRepository getAdminRepository() {
        return adminRepository;
    }

    public BannedUserRepository getBannedUserRepository() {
        return bannedUserRepository;
    }

    public ChatRepository getChatRepository() {
        return chatRepository;
    }

    public DonationRepository getDonationRepository() {
        return donationRepository;
    }

    public FulfilledDonationRepository getfulfilledDonationRepository() {
        return fulfilledDonationRepository;
    }

    public NormalRepository getNormalUserRepository() {
        return normalUserRepository;
    }

    public Owner getOwner() {
        return owner;
    }

    public void setAdminRepository(AdminRepository adminRepository) {
        this.adminRepository = adminRepository;
    }

    public void setBannedUserRepository(BannedUserRepository bannedUserRepository) {
        this.bannedUserRepository = bannedUserRepository;
    }

    public void setChatRepository(ChatRepository chatRepository) {
        this.chatRepository = chatRepository;
    }

    public void setDonationRepository(DonationRepository donationRepository) {
        this.donationRepository = donationRepository;
    }

    public void setfulfilledDonationRepository(FulfilledDonationRepository fulfilledDonationRepository) {
        this.fulfilledDonationRepository = fulfilledDonationRepository;
    }

    public void setNormalUserRepository(NormalRepository normalUserRepository) {
        this.normalUserRepository = normalUserRepository;
    }

    public void setOwner(Owner owner) {
        this.owner = owner;
    }


}
