package org.example.hackathon_de04.service;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.hackathon_de04.model.entity.*;
import org.example.hackathon_de04.repository.*;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class DatabaseInitializeService {

    private final PitchTypeRepository pitchTypeRepository;
    private final PitchRepository pitchRepository;
    private final PlayerRepository playerRepository;

    @PostConstruct
    public void initializeDatabase() {
        if (pitchTypeRepository.count() == 0) {
            log.info("Initializing sample data for GoalZone Sports Complex...");
            PitchType pitch5 = pitchTypeRepository.save(new PitchType(null, "Sân 5 người", "Sân bóng đá 5 người cỏ nhân tạo chuẩn FIFA"));
            PitchType pitch7 = pitchTypeRepository.save(new PitchType(null, "Sân 7 người", "Sân bóng đá 7 người cỏ nhân tạo chuẩn FIFA"));
            
            pitchRepository.saveAll(List.of(
                new Pitch(null, "Sân 5A", "Sân 5 người cỏ nhân tạo - Cơ sở 1 Thủ Đức", new BigDecimal("300000"), 5, null, pitch5),
                new Pitch(null, "Sân 5B", "Sân 5 người cỏ nhân tạo - Cơ sở 1 Thủ Đức", new BigDecimal("300000"), 3, null, pitch5),
                new Pitch(null, "Sân 5C", "Sân 5 người cỏ nhân tạo - Cơ sở 2 Tây Hồ Hà Nội", new BigDecimal("300000"), 4, null, pitch5),
                new Pitch(null, "Sân 7A", "Sân 7 người cỏ nhân tạo - Cơ sở 1 Thủ Đức", new BigDecimal("500000"), 2, null, pitch7),
                new Pitch(null, "Sân 7B", "Sân 7 người cỏ nhân tạo - Cơ sở 2 Tây Hồ Hà Nội", new BigDecimal("500000"), 6, null, pitch7)
            ));
            
            playerRepository.saveAll(List.of(
                new Player(null, "Nguyễn Văn A", "0901234567", "nguyenvana@example.com", "Thủ Đức, TP.HCM"),
                new Player(null, "Trần Thị B", "0912345678", "tranthib@example.com", "Tây Hồ, Hà Nội")
            ));
        }
    }
}

