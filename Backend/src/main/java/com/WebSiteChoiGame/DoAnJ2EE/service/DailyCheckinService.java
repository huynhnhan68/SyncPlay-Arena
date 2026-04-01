package com.WebSiteChoiGame.DoAnJ2EE.service;

import com.WebSiteChoiGame.DoAnJ2EE.dto.DailyCheckinDTO;
import com.WebSiteChoiGame.DoAnJ2EE.entity.DailyCheckin;

import java.time.LocalDate;
import java.util.List;

public interface DailyCheckinService {
    
    // Điểm danh hàng ngày
    DailyCheckinDTO checkin(String username);
    
    // Lấy thông tin điểm danh của user
    DailyCheckinDTO getCheckinInfo(String username);
    
    // Lấy lịch sử điểm danh của user
    List<DailyCheckinDTO> getCheckinHistory(String username);
    
    // Kiểm tra user có thể điểm danh hôm nay không
    boolean canCheckinToday(String username);
    
    // Lấy số ngày điểm danh liên tiếp hiện tại
    Integer getCurrentStreak(String username);
    
    // Tính toán coin reward cho ngày tiếp theo
    Integer calculateNextDayReward(String username);
} 