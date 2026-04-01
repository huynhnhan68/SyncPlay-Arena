package com.WebSiteChoiGame.DoAnJ2EE.controller;

import com.WebSiteChoiGame.DoAnJ2EE.dto.RewardCardDTO;
import com.WebSiteChoiGame.DoAnJ2EE.entity.CardType;
import com.WebSiteChoiGame.DoAnJ2EE.entity.User;
import com.WebSiteChoiGame.DoAnJ2EE.entity.UserCoins;
import com.WebSiteChoiGame.DoAnJ2EE.repository.UserCoinsRepository;
import com.WebSiteChoiGame.DoAnJ2EE.repository.UserRepository;
import com.WebSiteChoiGame.DoAnJ2EE.service.RewardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/admin/rewards")
@CrossOrigin(origins = "http://localhost:5173", allowCredentials = "true")
public class RewardController {

    @Autowired
    private RewardService rewardService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserCoinsRepository userCoinsRepository;

    @GetMapping("/test")
    public ResponseEntity<String> test() {
        return ResponseEntity.ok("Reward API is working!");
    }

    @GetMapping("/users")
    public ResponseEntity<List<User>> getAllUsers() {
        try {
            List<User> users = userRepository.findAll();
            return ResponseEntity.ok(users);
        } catch (Exception e) {
            System.err.println("Error in getAllUsers: " + e.getMessage());
            e.printStackTrace();
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/user-coins")
    public ResponseEntity<List<UserCoins>> getAllUserCoins() {
        try {
            List<UserCoins> userCoins = userCoinsRepository.findAll();
            return ResponseEntity.ok(userCoins);
        } catch (Exception e) {
            System.err.println("Error in getAllUserCoins: " + e.getMessage());
            e.printStackTrace();
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/top-users")
    public ResponseEntity<List<RewardCardDTO>> getTop10UsersByCoins() {
        try {
            List<RewardCardDTO> topUsers = rewardService.getTop10UsersByCoins();
            return ResponseEntity.ok(topUsers);
        } catch (Exception e) {
            System.err.println("Error in getTop10UsersByCoins: " + e.getMessage());
            e.printStackTrace();
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/card-types")
    public ResponseEntity<List<CardType>> getAllCardTypes() {
        try {
            List<CardType> cardTypes = rewardService.getAllCardTypes();
            return ResponseEntity.ok(cardTypes);
        } catch (Exception e) {
            System.err.println("Error in getAllCardTypes: " + e.getMessage());
            e.printStackTrace();
            return ResponseEntity.badRequest().build();
        }
    }

    @PostMapping("/send-card")
    public ResponseEntity<RewardCardDTO> sendRewardCard(
            @RequestParam Integer userID,
            @RequestParam Integer cardTypeID,
            @RequestParam String cardCode,
            @RequestParam String serialCode,
            @RequestParam Integer denomination,
            @RequestParam(required = false) String expiryDate,
            @RequestParam(required = false) Integer topRank) {
        try {
            RewardCardDTO rewardCard = rewardService.sendRewardCard(
                userID, cardTypeID, cardCode, serialCode, denomination, expiryDate, topRank);
            return ResponseEntity.ok(rewardCard);
        } catch (Exception e) {
            System.err.println("Error in sendRewardCard: " + e.getMessage());
            e.printStackTrace();
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/history")
    public ResponseEntity<List<RewardCardDTO>> getRewardCardHistory() {
        try {
            List<RewardCardDTO> history = rewardService.getRewardCardHistory();
            return ResponseEntity.ok(history);
        } catch (Exception e) {
            System.err.println("Error in getRewardCardHistory: " + e.getMessage());
            e.printStackTrace();
            return ResponseEntity.badRequest().build();
        }
    }
}
