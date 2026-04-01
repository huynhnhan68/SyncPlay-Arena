package com.WebSiteChoiGame.DoAnJ2EE.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class DailyCheckinDTO {
    private Integer checkinID;
    private Integer userID;
    private String username;
    private LocalDate checkinDate;
    private Integer dayStreak;
    private Integer coinReward;
    private boolean canCheckinToday;
    private Integer currentStreak;
    private LocalDateTime nextCheckinTime;

    // Constructors
    public DailyCheckinDTO() {}

    public DailyCheckinDTO(Integer userID, String username, LocalDate checkinDate, Integer dayStreak, Integer coinReward) {
        this.userID = userID;
        this.username = username;
        this.checkinDate = checkinDate;
        this.dayStreak = dayStreak;
        this.coinReward = coinReward;
    }

    // Getters and setters
    public Integer getCheckinID() { return checkinID; }
    public void setCheckinID(Integer checkinID) { this.checkinID = checkinID; }

    public Integer getUserID() { return userID; }
    public void setUserID(Integer userID) { this.userID = userID; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public LocalDate getCheckinDate() { return checkinDate; }
    public void setCheckinDate(LocalDate checkinDate) { this.checkinDate = checkinDate; }

    public Integer getDayStreak() { return dayStreak; }
    public void setDayStreak(Integer dayStreak) { this.dayStreak = dayStreak; }

    public Integer getCoinReward() { return coinReward; }
    public void setCoinReward(Integer coinReward) { this.coinReward = coinReward; }

    public boolean isCanCheckinToday() { return canCheckinToday; }
    public void setCanCheckinToday(boolean canCheckinToday) { this.canCheckinToday = canCheckinToday; }

    public Integer getCurrentStreak() { return currentStreak; }
    public void setCurrentStreak(Integer currentStreak) { this.currentStreak = currentStreak; }

    public LocalDateTime getNextCheckinTime() { return nextCheckinTime; }
    public void setNextCheckinTime(LocalDateTime nextCheckinTime) { this.nextCheckinTime = nextCheckinTime; }
} 