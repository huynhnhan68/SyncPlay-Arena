package com.WebSiteChoiGame.DoAnJ2EE.repository;

import com.WebSiteChoiGame.DoAnJ2EE.entity.RewardCard;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RewardCardRepository extends JpaRepository<RewardCard, Integer> {
    
    @Query("SELECT rc FROM RewardCard rc WHERE rc.user.userID = :userID ORDER BY rc.sentAt DESC")
    List<RewardCard> findByUserID(@Param("userID") Integer userID);
    
    @Query("SELECT rc FROM RewardCard rc ORDER BY rc.sentAt DESC")
    List<RewardCard> findAllOrderBySentAtDesc();
}
