package com.WebSiteChoiGame.DoAnJ2EE.controller;

import com.WebSiteChoiGame.DoAnJ2EE.dto.UserCoinsDTO;
import com.WebSiteChoiGame.DoAnJ2EE.dto.CoinTransactionDTO;
import com.WebSiteChoiGame.DoAnJ2EE.service.CoinService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user/coins")
@CrossOrigin(origins = "http://localhost:5173", allowCredentials = "true")
public class UserCoinController {
    
    @Autowired
    private CoinService coinService;

    // Lấy thông tin coin của user hiện tại
    @GetMapping("/my-coins")
    public UserCoinsDTO getUserCoins(@RequestParam String username) {
        System.out.println("[DEBUG] API getUserCoins called for username: " + username);
        return coinService.getUserCoinsByUsername(username);
    }

    // Lấy lịch sử giao dịch coin của user hiện tại
    @GetMapping("/my-transactions")
    public List<CoinTransactionDTO> getMyTransactions(@RequestParam String username) {
        return coinService.getUserTransactionsByUsername(username);
    }

    // Thưởng coin khi chơi game
    @PostMapping("/game-score-reward")
    public UserCoinsDTO rewardCoinsForGameScore(@RequestBody GameScoreRewardRequest request) {
        System.out.println("[DEBUG] API game-score-reward called for username: " + request.getUsername() + " with score: " + request.getScore());
        return coinService.rewardCoinsForGameScore(request.getUsername(), request.getScore(), request.getGameId());
    }

    public static class GameScoreRewardRequest {
        private String username;
        private int score;
        private Integer gameId;
        public String getUsername() { return username; }
        public void setUsername(String username) { this.username = username; }
        public int getScore() { return score; }
        public void setScore(int score) { this.score = score; }
        public Integer getGameId() { return gameId; }
        public void setGameId(Integer gameId) { this.gameId = gameId; }
    }
} 