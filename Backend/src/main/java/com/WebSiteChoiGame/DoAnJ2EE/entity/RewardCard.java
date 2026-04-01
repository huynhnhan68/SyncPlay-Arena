package com.WebSiteChoiGame.DoAnJ2EE.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "RewardCards")
public class RewardCard {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "RewardCardID")
    private Integer rewardCardID;

    @ManyToOne
    @JoinColumn(name = "UserID", nullable = false)
    private User user;

    @ManyToOne
    @JoinColumn(name = "CardTypeID", nullable = false)
    private CardType cardType;

    @Column(name = "CardCode", nullable = false)
    private String cardCode;

    @Column(name = "SerialCode", nullable = false)
    private String serialCode;

    @Column(name = "Denomination", nullable = false)
    private Integer denomination;

    @Column(name = "ExpiryDate")
    private LocalDate expiryDate;

    @Column(name = "Status")
    private String status;

    @Column(name = "SentAt")
    private LocalDateTime sentAt;

    @Column(name = "UsedAt")
    private LocalDateTime usedAt;

    @Column(name = "TopRank")
    private Integer topRank; // Top 1, 2, 3

    // Constructors
    public RewardCard() {}

    public RewardCard(User user, CardType cardType, String cardCode, String serialCode, 
                     Integer denomination, LocalDate expiryDate, Integer topRank) {
        this.user = user;
        this.cardType = cardType;
        this.cardCode = cardCode;
        this.serialCode = serialCode;
        this.denomination = denomination;
        this.expiryDate = expiryDate;
        this.status = "sent";
        this.sentAt = LocalDateTime.now();
        this.topRank = topRank;
    }

    // Getters and Setters
    public Integer getRewardCardID() {
        return rewardCardID;
    }

    public void setRewardCardID(Integer rewardCardID) {
        this.rewardCardID = rewardCardID;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public CardType getCardType() {
        return cardType;
    }

    public void setCardType(CardType cardType) {
        this.cardType = cardType;
    }

    public String getCardCode() {
        return cardCode;
    }

    public void setCardCode(String cardCode) {
        this.cardCode = cardCode;
    }

    public String getSerialCode() {
        return serialCode;
    }

    public void setSerialCode(String serialCode) {
        this.serialCode = serialCode;
    }

    public Integer getDenomination() {
        return denomination;
    }

    public void setDenomination(Integer denomination) {
        this.denomination = denomination;
    }

    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(LocalDate expiryDate) {
        this.expiryDate = expiryDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getSentAt() {
        return sentAt;
    }

    public void setSentAt(LocalDateTime sentAt) {
        this.sentAt = sentAt;
    }

    public LocalDateTime getUsedAt() {
        return usedAt;
    }

    public void setUsedAt(LocalDateTime usedAt) {
        this.usedAt = usedAt;
    }

    public Integer getTopRank() {
        return topRank;
    }

    public void setTopRank(Integer topRank) {
        this.topRank = topRank;
    }


    
}


