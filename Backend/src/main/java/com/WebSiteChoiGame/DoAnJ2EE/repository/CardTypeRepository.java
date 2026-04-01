package com.WebSiteChoiGame.DoAnJ2EE.repository;

import com.WebSiteChoiGame.DoAnJ2EE.entity.CardType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CardTypeRepository extends JpaRepository<CardType, Integer> {
    
    @Query("SELECT ct FROM CardType ct WHERE ct.isActive = true ORDER BY ct.cardTypeName")
    List<CardType> findAllActive();
}
