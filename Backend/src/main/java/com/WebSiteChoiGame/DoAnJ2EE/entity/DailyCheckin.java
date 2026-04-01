package com.WebSiteChoiGame.DoAnJ2EE.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "DailyCheckins")
public class DailyCheckin {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer checkinID;

    @ManyToOne
    @JoinColumn(name = "UserID", nullable = false)
    @JsonIgnoreProperties("dailyCheckins")
    private User user;

    @Column(name = "CheckinDate", nullable = false)
    private LocalDate checkinDate;

    @Column(name = "DayStreak", nullable = false)
    private Integer dayStreak;

    @Column(name = "CoinReward", nullable = false)
    private Integer coinReward;

    @Column(name = "CreatedAt")
    private LocalDateTime createdAt;

    // Constructors
    public DailyCheckin() {}

    public DailyCheckin(User user, LocalDate checkinDate, Integer dayStreak, Integer coinReward) {
        this.user = user;
        this.checkinDate = checkinDate;
        this.dayStreak = dayStreak;
        this.coinReward = coinReward;
        this.createdAt = LocalDateTime.now();
    }

    // Getters and setters
    public Integer getCheckinID() { return checkinID; }
    public void setCheckinID(Integer checkinID) { this.checkinID = checkinID; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public LocalDate getCheckinDate() { return checkinDate; }
    public void setCheckinDate(LocalDate checkinDate) { this.checkinDate = checkinDate; }

    public Integer getDayStreak() { return dayStreak; }
    public void setDayStreak(Integer dayStreak) { this.dayStreak = dayStreak; }

    public Integer getCoinReward() { return coinReward; }
    public void setCoinReward(Integer coinReward) { this.coinReward = coinReward; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
} 