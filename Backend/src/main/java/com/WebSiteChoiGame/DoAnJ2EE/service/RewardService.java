package com.WebSiteChoiGame.DoAnJ2EE.service;

import com.WebSiteChoiGame.DoAnJ2EE.dto.RewardCardDTO;
import com.WebSiteChoiGame.DoAnJ2EE.entity.CardType;

import java.util.List;

public interface RewardService {
    
    // Lấy danh sách top 10 user có coin cao nhất
    List<RewardCardDTO> getTop10UsersByCoins();
    
    // Lấy danh sách loại thẻ cào
    List<CardType> getAllCardTypes();
    
    // Phát thẻ cào cho user
    RewardCardDTO sendRewardCard(Integer userID, Integer cardTypeID, String cardCode, 
                                String serialCode, Integer denomination, String expiryDate, Integer topRank);
    
    // Lấy lịch sử phát thẻ cào
    List<RewardCardDTO> getRewardCardHistory();
}
