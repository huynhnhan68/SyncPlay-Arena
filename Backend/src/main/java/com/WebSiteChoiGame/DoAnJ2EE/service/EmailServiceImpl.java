package com.WebSiteChoiGame.DoAnJ2EE.service;

import com.WebSiteChoiGame.DoAnJ2EE.entity.RewardCard;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.time.format.DateTimeFormatter;

@Service
public class EmailServiceImpl implements EmailService {

    @Autowired
    private JavaMailSender mailSender;

    @Override
    public void sendRewardCardEmail(RewardCard rewardCard) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(rewardCard.getUser().getEmail());
            message.setSubject("🎁 Thông báo phát thẻ cào thành công");
            message.setText(generateRewardCardEmailContent(rewardCard));
            
            mailSender.send(message);
            System.out.println("Email thông báo phát thẻ cào đã được gửi đến: " + rewardCard.getUser().getEmail());
        } catch (Exception e) {
            System.err.println("Lỗi khi gửi email: " + e.getMessage());
            // In ra console để debug
            System.out.println("=== EMAIL THÔNG BÁO PHÁT THẺ CÀO ===");
            System.out.println("Gửi đến: " + rewardCard.getUser().getEmail());
            System.out.println("Chủ đề: 🎁 Thông báo phát thẻ cào thành công");
            System.out.println("Nội dung email:");
            System.out.println(generateRewardCardEmailContent(rewardCard));
            System.out.println("=====================================");
        }
    }

    @Override
    public void sendTopRankCongratulationsEmail(RewardCard rewardCard) {
        if (rewardCard.getTopRank() != null) {
            try {
                SimpleMailMessage message = new SimpleMailMessage();
                message.setTo(rewardCard.getUser().getEmail());
                message.setSubject("🏆 Chúc mừng bạn đã đạt Top " + rewardCard.getTopRank() + "!");
                message.setText(generateTopRankEmailContent(rewardCard));
                
                mailSender.send(message);
                System.out.println("Email chúc mừng Top " + rewardCard.getTopRank() + " đã được gửi đến: " + rewardCard.getUser().getEmail());
            } catch (Exception e) {
                System.err.println("Lỗi khi gửi email chúc mừng: " + e.getMessage());
                // In ra console để debug
                System.out.println("=== EMAIL CHÚC MỪNG TOP RANK ===");
                System.out.println("Gửi đến: " + rewardCard.getUser().getEmail());
                System.out.println("Chủ đề: 🏆 Chúc mừng bạn đã đạt Top " + rewardCard.getTopRank() + "!");
                System.out.println("Nội dung email:");
                System.out.println(generateTopRankEmailContent(rewardCard));
                System.out.println("=================================");
            }
        }
    }

    // PHƯƠNG ÁN 1: Style đơn giản với ngăn cách bằng dấu gạch
    private String generateRewardCardEmailContent(RewardCard rewardCard) {
        StringBuilder content = new StringBuilder();
        
        content.append("\n");
        content.append("🎁 THẺ CÀO ĐÃ PHÁT!\n");
        content.append("─────────────────────────────────────────────────\n\n");
        
        content.append("Kính chào ").append(rewardCard.getUser().getUsername()).append(",\n\n");
        content.append("🎉 Chúc mừng bạn! Bạn đã nhận được thẻ cào từ hệ thống.\n\n");
        
        content.append("📋 THÔNG TIN THẺ CÀO\n");
        content.append("─────────────────────────────────────────────────\n");
        content.append("🏷️  Loại thẻ     : ").append(rewardCard.getCardType().getCardTypeName()).append("\n");
        content.append("🔢  Mã thẻ       : ").append(rewardCard.getCardCode()).append("\n");
        content.append("🏷️  Mã seri      : ").append(rewardCard.getSerialCode()).append("\n");
        content.append("💰  Mệnh giá     : ").append(String.format("%,d₫", rewardCard.getDenomination())).append("\n");
        
        if (rewardCard.getExpiryDate() != null) {
            content.append("⏰  Hạn sử dụng  : ").append(rewardCard.getExpiryDate().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))).append("\n");
        }
        
        content.append("📅  Ngày phát    : ").append(rewardCard.getSentAt().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"))).append("\n");
        content.append("─────────────────────────────────────────────────\n\n");
        
        content.append("✨ Cảm ơn bạn đã tham gia hệ thống!\n");
        content.append("💌 Chúc bạn có những trải nghiệm tuyệt vời!\n\n");
        
        content.append("═════════════════════════════════════════════════\n");
        content.append("                Trân trọng,\n");
        content.append("           Ban quản trị hệ thống\n");
        content.append("═════════════════════════════════════════════════");
        
        return content.toString();
    }

    private String generateTopRankEmailContent(RewardCard rewardCard) {
        StringBuilder content = new StringBuilder();
        
        content.append("\n");
        content.append("🏆 CHÚC MỪNG TOP RANK!\n");
        content.append("─────────────────────────────────────────────────\n\n");
        
        content.append("Kính chào ").append(rewardCard.getUser().getUsername()).append(",\n\n");
        
        content.append("🎉 CHÚC MỪNG BẠN! 🎉\n");
        content.append("Bạn đã xuất sắc đạt được ⭐ TOP ").append(rewardCard.getTopRank()).append(" ⭐\n");
        content.append("trong bảng xếp hạng coin!\n\n");
        
        content.append("🎁 PHẦN THƯỞNG CỦA BẠN\n");
        content.append("─────────────────────────────────────────────────\n");
        content.append("🏷️  Loại thẻ     : ").append(rewardCard.getCardType().getCardTypeName()).append("\n");
        content.append("🔢  Mã thẻ       : ").append(rewardCard.getCardCode()).append("\n");
        content.append("🏷️  Mã seri      : ").append(rewardCard.getSerialCode()).append("\n");
        content.append("💰  Mệnh giá     : ").append(String.format("%,d₫", rewardCard.getDenomination())).append("\n");
        
        if (rewardCard.getExpiryDate() != null) {
            content.append("⏰  Hạn sử dụng  : ").append(rewardCard.getExpiryDate().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))).append("\n");
        }
        
        content.append("─────────────────────────────────────────────────\n\n");
        
        content.append("🎊 Chúc mừng bạn đã đạt được thành tích xuất sắc!\n");
        content.append("💪 Hãy tiếp tục phấn đấu để duy trì vị trí top nhé!\n\n");
        
        content.append("═════════════════════════════════════════════════\n");
        content.append("                Trân trọng,\n");
        content.append("           Ban quản trị hệ thống\n");
        content.append("═════════════════════════════════════════════════");
        
        return content.toString();
    }

    // PHƯƠNG ÁN 2: Style với emoji decorations
    private String generateRewardCardEmailContentV2(RewardCard rewardCard) {
        StringBuilder content = new StringBuilder();
        
        content.append("\n");
        content.append("🎁✨🎁✨🎁✨🎁✨🎁✨🎁✨🎁\n");
        content.append("        THẺ CÀO ĐÃ PHÁT!\n");
        content.append("🎁✨🎁✨🎁✨🎁✨🎁✨🎁✨🎁\n\n");
        
        content.append("Chào ").append(rewardCard.getUser().getUsername()).append(" 👋\n\n");
        content.append("🎉 Chúc mừng! Bạn đã nhận được thẻ cào\n\n");
        
        content.append("📋 THÔNG TIN THẺ CÀO:\n");
        content.append("▫️ Loại thẻ: ").append(rewardCard.getCardType().getCardTypeName()).append("\n");
        content.append("▫️ Mã thẻ: ").append(rewardCard.getCardCode()).append("\n");
        content.append("▫️ Mã seri: ").append(rewardCard.getSerialCode()).append("\n");
        content.append("▫️ Mệnh giá: ").append(String.format("%,d₫", rewardCard.getDenomination())).append("\n");
        
        if (rewardCard.getExpiryDate() != null) {
            content.append("▫️ Hạn dùng: ").append(rewardCard.getExpiryDate().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))).append("\n");
        }
        
        content.append("▫️ Ngày phát: ").append(rewardCard.getSentAt().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"))).append("\n\n");
        
        content.append("✨ Cảm ơn bạn đã tham gia! ✨\n");
        content.append("🌟 Chúc bạn vui vẻ! 🌟\n\n");
        
        content.append("💌 Trân trọng,\n");
        content.append("🎮 Ban quản trị hệ thống");
        
        return content.toString();
    }

    // PHƯƠNG ÁN 3: Style table-like đơn giản
    private String generateRewardCardEmailContentV3(RewardCard rewardCard) {
        StringBuilder content = new StringBuilder();
        
        content.append("\n🎁 THẺ CÀO ĐÃ PHÁT!\n\n");
        
        content.append("Kính chào ").append(rewardCard.getUser().getUsername()).append(",\n\n");
        content.append("🎉 Chúc mừng bạn đã nhận được thẻ cào!\n\n");
        
        content.append("THÔNG TIN THẺ CÀO:\n");
        content.append("┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄\n");
        content.append("Loại thẻ      │ ").append(rewardCard.getCardType().getCardTypeName()).append("\n");
        content.append("Mã thẻ        │ ").append(rewardCard.getCardCode()).append("\n");
        content.append("Mã seri       │ ").append(rewardCard.getSerialCode()).append("\n");
        content.append("Mệnh giá      │ ").append(String.format("%,d₫", rewardCard.getDenomination())).append("\n");
        
        if (rewardCard.getExpiryDate() != null) {
            content.append("Hạn sử dụng   │ ").append(rewardCard.getExpiryDate().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))).append("\n");
        }
        
        content.append("Ngày phát     │ ").append(rewardCard.getSentAt().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"))).append("\n");
        content.append("┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄\n\n");
        
        content.append("✨ Cảm ơn bạn đã tham gia hệ thống!\n");
        content.append("💝 Chúc bạn có những trải nghiệm tuyệt vời!\n\n");
        
        content.append("Trân trọng,\n");
        content.append("Ban quản trị hệ thống");
        
        return content.toString();
    }
}