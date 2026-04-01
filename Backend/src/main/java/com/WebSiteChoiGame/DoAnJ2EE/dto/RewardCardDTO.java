package com.WebSiteChoiGame.DoAnJ2EE.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class RewardCardDTO {
    private Integer rewardCardID;
    private Integer userID;
    private String username;
    private String userEmail;
    private Integer cardTypeID;
    private String cardTypeName;
    private String cardCode;
    private String serialCode;
    private Integer denomination;
    private LocalDate expiryDate;
    private String status;
    private LocalDateTime sentAt;
    private LocalDateTime usedAt;
    private Integer topRank;

    // Constructors
    public RewardCardDTO() {}

    public RewardCardDTO(Integer rewardCardID, Integer userID, String username, String userEmail,
                        Integer cardTypeID, String cardTypeName, String cardCode, String serialCode,
                        Integer denomination, LocalDate expiryDate, String status, LocalDateTime sentAt,
                        LocalDateTime usedAt, Integer topRank) {
        this.rewardCardID = rewardCardID;
        this.userID = userID;
        this.username = username;
        this.userEmail = userEmail;
        this.cardTypeID = cardTypeID;
        this.cardTypeName = cardTypeName;
        this.cardCode = cardCode;
        this.serialCode = serialCode;
        this.denomination = denomination;
        this.expiryDate = expiryDate;
        this.status = status;
        this.sentAt = sentAt;
        this.usedAt = usedAt;
        this.topRank = topRank;
    }

    // Getters and Setters
    public Integer getRewardCardID() {
        return rewardCardID;
    }

    public void setRewardCardID(Integer rewardCardID) {
        this.rewardCardID = rewardCardID;
    }

    public Integer getUserID() {
        return userID;
    }

    public void setUserID(Integer userID) {
        this.userID = userID;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    public Integer getCardTypeID() {
        return cardTypeID;
    }

    public void setCardTypeID(Integer cardTypeID) {
        this.cardTypeID = cardTypeID;
    }

    public String getCardTypeName() {
        return cardTypeName;
    }

    public void setCardTypeName(String cardTypeName) {
        this.cardTypeName = cardTypeName;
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
