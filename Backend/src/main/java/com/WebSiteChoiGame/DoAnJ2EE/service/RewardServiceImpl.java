package com.WebSiteChoiGame.DoAnJ2EE.service;

import com.WebSiteChoiGame.DoAnJ2EE.dto.RewardCardDTO;
import com.WebSiteChoiGame.DoAnJ2EE.entity.CardType;
import com.WebSiteChoiGame.DoAnJ2EE.entity.RewardCard;
import com.WebSiteChoiGame.DoAnJ2EE.entity.User;
import com.WebSiteChoiGame.DoAnJ2EE.entity.UserCoins;
import com.WebSiteChoiGame.DoAnJ2EE.repository.CardTypeRepository;
import com.WebSiteChoiGame.DoAnJ2EE.repository.RewardCardRepository;
import com.WebSiteChoiGame.DoAnJ2EE.repository.UserCoinsRepository;
import com.WebSiteChoiGame.DoAnJ2EE.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class RewardServiceImpl implements RewardService {

    @Autowired
    private UserCoinsRepository userCoinsRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CardTypeRepository cardTypeRepository;

    @Autowired
    private RewardCardRepository rewardCardRepository;

    @Autowired
    private EmailService emailService;

    @Override
    public List<RewardCardDTO> getTop10UsersByCoins() {
        try {
            // Lấy tất cả UserCoins hiện có
            List<UserCoins> allUserCoins = userCoinsRepository.findAll();
            
            // Nếu không có dữ liệu, trả về danh sách rỗng
            if (allUserCoins.isEmpty()) {
                System.out.println("No UserCoins found in database");
                return List.of();
            }
            
            // Sắp xếp theo coinAmount giảm dần và lấy top 10
            List<UserCoins> topUsers = allUserCoins.stream()
                .sorted((a, b) -> b.getCoinAmount().compareTo(a.getCoinAmount()))
                .limit(10)
                .collect(Collectors.toList());
            
            return topUsers.stream().map(userCoins -> {
                User user = userCoins.getUser();
                return new RewardCardDTO(
                    null, // rewardCardID
                    user.getUserID(),
                    user.getUsername(),
                    user.getEmail(),
                    null, // cardTypeID
                    null, // cardTypeName
                    null, // cardCode
                    null, // serialCode
                    userCoins.getCoinAmount(), // denomination (sử dụng coinAmount)
                    null, // expiryDate
                    null, // status
                    null, // sentAt
                    null, // usedAt
                    null  // topRank
                );
            }).collect(Collectors.toList());
        } catch (Exception e) {
            System.err.println("Error in getTop10UsersByCoins: " + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }

    @Override
    public List<CardType> getAllCardTypes() {
        return cardTypeRepository.findAllActive();
    }

    @Override
    @Transactional
    public RewardCardDTO sendRewardCard(Integer userID, Integer cardTypeID, String cardCode, 
                                       String serialCode, Integer denomination, String expiryDate, Integer topRank) {
        
        User user = userRepository.findById(userID)
                .orElseThrow(() -> new RuntimeException("User không tồn tại"));
        
        CardType cardType = cardTypeRepository.findById(cardTypeID)
                .orElseThrow(() -> new RuntimeException("Loại thẻ không tồn tại"));
        
        // Parse expiry date
        LocalDate expiry = null;
        if (expiryDate != null && !expiryDate.isEmpty()) {
            try {
                expiry = LocalDate.parse(expiryDate, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
            } catch (Exception e) {
                throw new RuntimeException("Định dạng ngày hết hạn không đúng (yyyy-MM-dd)");
            }
        }
        
        // Tạo reward card
        RewardCard rewardCard = new RewardCard(user, cardType, cardCode, serialCode, denomination, expiry, topRank);
        rewardCard = rewardCardRepository.save(rewardCard);
        
        // Gửi email
        emailService.sendRewardCardEmail(rewardCard);
        
        // Nếu có top rank, gửi email chúc mừng
        if (topRank != null) {
            emailService.sendTopRankCongratulationsEmail(rewardCard);
        }
        
        // Trả về DTO
        return new RewardCardDTO(
            rewardCard.getRewardCardID(),
            rewardCard.getUser().getUserID(),
            rewardCard.getUser().getUsername(),
            rewardCard.getUser().getEmail(),
            rewardCard.getCardType().getCardTypeID(),
            rewardCard.getCardType().getCardTypeName(),
            rewardCard.getCardCode(),
            rewardCard.getSerialCode(),
            rewardCard.getDenomination(),
            rewardCard.getExpiryDate(),
            rewardCard.getStatus(),
            rewardCard.getSentAt(),
            rewardCard.getUsedAt(),
            rewardCard.getTopRank()
        );
    }

    @Override
    public List<RewardCardDTO> getRewardCardHistory() {
        List<RewardCard> rewardCards = rewardCardRepository.findAllOrderBySentAtDesc();
        
        return rewardCards.stream().map(rc -> new RewardCardDTO(
            rc.getRewardCardID(),
            rc.getUser().getUserID(),
            rc.getUser().getUsername(),
            rc.getUser().getEmail(),
            rc.getCardType().getCardTypeID(),
            rc.getCardType().getCardTypeName(),
            rc.getCardCode(),
            rc.getSerialCode(),
            rc.getDenomination(),
            rc.getExpiryDate(),
            rc.getStatus(),
            rc.getSentAt(),
            rc.getUsedAt(),
            rc.getTopRank()
        )).collect(Collectors.toList());
    }
}
