package com.WebSiteChoiGame.DoAnJ2EE.controller;

import com.WebSiteChoiGame.DoAnJ2EE.dto.DailyCheckinDTO;
import com.WebSiteChoiGame.DoAnJ2EE.service.DailyCheckinService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import com.WebSiteChoiGame.DoAnJ2EE.repository.UserRepository;

@RestController
@RequestMapping("/api/user/daily-checkin")
@CrossOrigin(origins = {"http://localhost:5173", "http://localhost:3000"}, allowCredentials = "true")
public class DailyCheckinController {

    @Autowired
    private DailyCheckinService dailyCheckinService;

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/checkin")
    public ResponseEntity<?> checkin(@RequestParam String username) {
        try {
            DailyCheckinDTO result = dailyCheckinService.checkin(username);
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/info")
    public ResponseEntity<DailyCheckinDTO> getCheckinInfo(@RequestParam String username) {
        try {
            DailyCheckinDTO info = dailyCheckinService.getCheckinInfo(username);
            return ResponseEntity.ok(info);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/history")
    public ResponseEntity<List<DailyCheckinDTO>> getCheckinHistory(@RequestParam String username) {
        try {
            List<DailyCheckinDTO> history = dailyCheckinService.getCheckinHistory(username);
            return ResponseEntity.ok(history);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/can-checkin")
    public ResponseEntity<Boolean> canCheckinToday(@RequestParam String username) {
        try {
            boolean canCheckin = dailyCheckinService.canCheckinToday(username);
            return ResponseEntity.ok(canCheckin);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/current-streak")
    public ResponseEntity<Integer> getCurrentStreak(@RequestParam String username) {
        try {
            Integer streak = dailyCheckinService.getCurrentStreak(username);
            return ResponseEntity.ok(streak);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/next-reward")
    public ResponseEntity<Integer> getNextDayReward(@RequestParam String username) {
        try {
            Integer reward = dailyCheckinService.calculateNextDayReward(username);
            return ResponseEntity.ok(reward);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/test-user")
    public ResponseEntity<String> testUser(@RequestParam String username) {
        try {
            boolean exists = userRepository.findByUsername(username).isPresent();
            return ResponseEntity.ok("User '" + username + "' exists: " + exists);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        }
    }
} 