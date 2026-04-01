package com.WebSiteChoiGame.DoAnJ2EE.service;

import com.WebSiteChoiGame.DoAnJ2EE.dto.DailyCheckinDTO;
import com.WebSiteChoiGame.DoAnJ2EE.entity.DailyCheckin;
import com.WebSiteChoiGame.DoAnJ2EE.entity.User;
import com.WebSiteChoiGame.DoAnJ2EE.entity.UserCoins;
import com.WebSiteChoiGame.DoAnJ2EE.entity.CoinTransaction;
import com.WebSiteChoiGame.DoAnJ2EE.repository.DailyCheckinRepository;
import com.WebSiteChoiGame.DoAnJ2EE.repository.UserRepository;
import com.WebSiteChoiGame.DoAnJ2EE.repository.UserCoinsRepository;
import com.WebSiteChoiGame.DoAnJ2EE.repository.CoinTransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class DailyCheckinServiceImpl implements DailyCheckinService {

    private static final Logger logger = LoggerFactory.getLogger(DailyCheckinServiceImpl.class);

    @Autowired
    private DailyCheckinRepository dailyCheckinRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserCoinsRepository userCoinsRepository;

    @Autowired
    private CoinTransactionRepository coinTransactionRepository;

    @Override
    @Transactional
    public DailyCheckinDTO checkin(String username) {
        logger.info("Attempting to checkin for user: {}", username);
        LocalDate today = LocalDate.now();
        
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> {
                    logger.error("User not found: {}", username);
                    return new RuntimeException("User không tồn tại: " + username);
                });
        
        Integer userID = user.getUserID();
        logger.info("Found user: {} with ID: {}", username, userID);
        
        // Kiểm tra đã điểm danh hôm nay chưa
        if (dailyCheckinRepository.existsByUser_UserIDAndCheckinDate(userID, today)) {
            logger.warn("User {} already checked in today", username);
            throw new RuntimeException("Bạn đã điểm danh hôm nay rồi!");
        }

        // Tính toán streak và coin reward
        // Lấy streak hiện tại (bao gồm cả hôm nay nếu đã điểm danh)
        Integer currentStreak = getCurrentStreak(username);
        Integer newStreak = currentStreak + 1;
        
        // Reset về ngày 1 sau khi đạt ngày 7
        if (newStreak > 7) {
            newStreak = 1;
        }
        
        Integer coinReward = calculateCoinReward(newStreak);
        logger.info("User {} - Current streak: {}, New streak: {}, Coin reward: {}", 
                   username, currentStreak, newStreak, coinReward);

        // Tạo điểm danh mới
        DailyCheckin checkin = new DailyCheckin(user, today, newStreak, coinReward);
        dailyCheckinRepository.save(checkin);
        logger.info("Saved daily checkin for user: {}", username);

        // Cộng coin cho user
        UserCoins userCoins = userCoinsRepository.findByUser_UserID(userID)
                .orElseGet(() -> {
                    logger.info("Creating new UserCoins for user: {}", username);
                    UserCoins newUserCoins = new UserCoins(user, 0);
                    return userCoinsRepository.save(newUserCoins);
                });

        Integer oldBalance = userCoins.getCoinAmount();
        userCoins.setCoinAmount(oldBalance + coinReward);
        userCoinsRepository.save(userCoins);
        logger.info("Updated coins for user {}: {} + {} = {}", 
                   username, oldBalance, coinReward, oldBalance + coinReward);

        // Lưu transaction
        CoinTransaction transaction = new CoinTransaction();
        transaction.setUser(user);
        transaction.setTransactionType("daily_checkin");
        transaction.setAmount(coinReward);
        transaction.setBalanceAfter(oldBalance + coinReward);
        transaction.setDescription("Điểm danh ngày " + today + " (ngày thứ " + newStreak + ")");
        transaction.setCreatedAt(LocalDateTime.now());
        coinTransactionRepository.save(transaction);
        logger.info("Saved coin transaction for user: {}", username);

        return new DailyCheckinDTO(userID, user.getUsername(), today, newStreak, coinReward);
    }

    @Override
    public DailyCheckinDTO getCheckinInfo(String username) {
        logger.info("Getting checkin info for user: {}", username);
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> {
                    logger.error("User not found: {}", username);
                    return new RuntimeException("User không tồn tại: " + username);
                });
        
        Integer userID = user.getUserID();
        logger.info("Found user: {} with ID: {}", username, userID);
        
        LocalDate today = LocalDate.now();
        boolean canCheckinToday = !dailyCheckinRepository.existsByUser_UserIDAndCheckinDate(userID, today);
        Integer currentStreak = getCurrentStreak(username);
        
        // Tính streak và reward sẽ hiển thị
        Integer displayStreak = currentStreak;
        Integer displayReward = 0;
        
        if (canCheckinToday) {
            // Chưa điểm danh hôm nay, hiển thị streak và reward sẽ có sau khi điểm danh
            displayStreak = currentStreak + 1;
            if (displayStreak > 7) {
                displayStreak = 1;
            }
            displayReward = calculateCoinReward(displayStreak);
        } else {
            // Đã điểm danh hôm nay, hiển thị streak và reward hiện tại
            // Cần lấy streak từ database vì đã điểm danh hôm nay
            DailyCheckin todayCheckin = dailyCheckinRepository.findByUser_UserIDAndCheckinDate(userID, today).orElse(null);
            if (todayCheckin != null) {
                displayStreak = todayCheckin.getDayStreak();
                displayReward = todayCheckin.getCoinReward();
                // Cập nhật currentStreak để bao gồm cả hôm nay
                currentStreak = displayStreak;
            } else {
                displayStreak = currentStreak;
                displayReward = calculateCoinReward(displayStreak);
            }
        }

        // Tính nextCheckinTime
        java.time.LocalDateTime nextCheckinTime = null;
        if (!canCheckinToday) {
            // Đã điểm danh hôm nay, lần tiếp theo là 00:00 ngày mai
            nextCheckinTime = today.plusDays(1).atStartOfDay();
        }

        logger.info("User {} - Can checkin today: {}, Current streak: {}, Display streak: {}, Display reward: {}, Next checkin: {}", 
                   username, canCheckinToday, currentStreak, displayStreak, displayReward, nextCheckinTime);

        DailyCheckinDTO dto = new DailyCheckinDTO();
        dto.setUserID(userID);
        dto.setCanCheckinToday(canCheckinToday);
        dto.setCurrentStreak(currentStreak); // Trả về currentStreak bao gồm cả hôm nay nếu đã điểm danh
        dto.setCoinReward(displayReward);
        dto.setDayStreak(displayStreak);
        dto.setNextCheckinTime(nextCheckinTime);

        return dto;
    }

    @Override
    public List<DailyCheckinDTO> getCheckinHistory(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User không tồn tại"));
        
        Integer userID = user.getUserID();
        List<DailyCheckin> checkins = dailyCheckinRepository.findByUser_UserIDOrderByCheckinDateDesc(userID);
        return checkins.stream()
                .map(checkin -> new DailyCheckinDTO(
                        checkin.getUser().getUserID(),
                        checkin.getUser().getUsername(),
                        checkin.getCheckinDate(),
                        checkin.getDayStreak(),
                        checkin.getCoinReward()
                ))
                .collect(Collectors.toList());
    }

    @Override
    public boolean canCheckinToday(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User không tồn tại"));
        
        Integer userID = user.getUserID();
        LocalDate today = LocalDate.now();
        return !dailyCheckinRepository.existsByUser_UserIDAndCheckinDate(userID, today);
    }

    @Override
    public Integer getCurrentStreak(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User không tồn tại"));
        
        Integer userID = user.getUserID();
        LocalDate today = LocalDate.now();
        List<DailyCheckin> recentCheckins = dailyCheckinRepository.findLatestCheckinsByUserID(userID);
        
        if (recentCheckins.isEmpty()) {
            return 0;
        }

        // Kiểm tra streak liên tiếp
        int streak = 0;
        LocalDate expectedDate = today.minusDays(1); // Bắt đầu từ ngày hôm qua
        
        for (DailyCheckin checkin : recentCheckins) {
            LocalDate checkinDate = checkin.getCheckinDate();
            
            // Nếu ngày điểm danh khớp với ngày mong đợi, tăng streak
            if (checkinDate.equals(expectedDate)) {
                streak++;
                expectedDate = expectedDate.minusDays(1);
            } else if (checkinDate.isBefore(expectedDate)) {
                // Nếu có khoảng trống, dừng streak
                break;
            }
            // Nếu ngày điểm danh sau ngày mong đợi, bỏ qua (có thể là dữ liệu cũ)
        }

        logger.info("User {} - Calculated current streak: {} (excluding today)", username, streak);
        return streak;
    }

    @Override
    public Integer calculateNextDayReward(String username) {
        Integer currentStreak = getCurrentStreak(username);
        Integer nextStreak = currentStreak + 1;
        // Reset về ngày 1 sau khi đạt ngày 7
        if (nextStreak > 7) {
            nextStreak = 1;
        }
        return calculateCoinReward(nextStreak);
    }

    private Integer calculateCoinReward(Integer dayStreak) {
        // Ngày 1: 1000 coin, ngày 2: 2000 coin, ..., ngày 7: 7000 coin
        // Từ ngày 8 trở đi: 7000 coin (không tăng nữa)
        if (dayStreak <= 7) {
            return dayStreak * 1000;
        } else {
            return 7000;
        }
    }
} 