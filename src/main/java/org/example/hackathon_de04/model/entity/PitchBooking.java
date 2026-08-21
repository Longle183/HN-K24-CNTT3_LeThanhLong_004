package org.example.hackathon_de04.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.hackathon_de04.model.constant.PitchBookingStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "pitchBookings")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PitchBooking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "player_id", nullable = false)
    private Player player;

    @Column(nullable = false)
    private LocalDateTime pitchBookingDate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private PitchBookingStatus status;

    @Column(nullable = false, precision = 14, scale = 2)
    private BigDecimal totalAmount;

    // Ghi chú nguồn gốc đơn hàng, ví dụ: "Đặt qua AI Chatbot"
    @Column(length = 255)
    private String note;
}
