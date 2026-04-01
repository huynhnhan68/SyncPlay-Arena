package com.WebSiteChoiGame.DoAnJ2EE.service;

import com.WebSiteChoiGame.DoAnJ2EE.entity.RewardCard;

public interface EmailService {
    
    // Gửi email thông báo phát thẻ cào
    void sendRewardCardEmail(RewardCard rewardCard);
    
    // Gửi email chúc mừng top rank
    void sendTopRankCongratulationsEmail(RewardCard rewardCard);
}
