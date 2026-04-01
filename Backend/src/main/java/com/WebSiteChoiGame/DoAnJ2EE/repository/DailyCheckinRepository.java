package com.WebSiteChoiGame.DoAnJ2EE.repository;

import com.WebSiteChoiGame.DoAnJ2EE.entity.DailyCheckin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface DailyCheckinRepository extends JpaRepository<DailyCheckin, Integer> {
    
    // Tìm điểm danh của user trong ngày cụ thể
    Optional<DailyCheckin> findByUser_UserIDAndCheckinDate(Integer userID, LocalDate checkinDate);
    
    // Tìm tất cả điểm danh của user
    List<DailyCheckin> findByUser_UserIDOrderByCheckinDateDesc(Integer userID);
    
    // Tìm điểm danh gần nhất của user
    @Query("SELECT dc FROM DailyCheckin dc WHERE dc.user.userID = :userID ORDER BY dc.checkinDate DESC")
    List<DailyCheckin> findLatestCheckinsByUserID(@Param("userID") Integer userID);
    
    // Kiểm tra user đã điểm danh hôm nay chưa
    boolean existsByUser_UserIDAndCheckinDate(Integer userID, LocalDate checkinDate);
    
    // Đếm số ngày điểm danh liên tiếp hiện tại
    @Query("SELECT COUNT(dc) FROM DailyCheckin dc WHERE dc.user.userID = :userID AND dc.checkinDate >= :startDate")
    Integer countConsecutiveDays(@Param("userID") Integer userID, @Param("startDate") LocalDate startDate);
} 