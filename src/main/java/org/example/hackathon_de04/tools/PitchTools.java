package org.example.hackathon_de04.tools;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.hackathon_de04.model.entity.Pitch;
import org.example.hackathon_de04.repository.PitchRepository;
import org.example.hackathon_de04.service.RAGService;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
@Slf4j
public class PitchTools {

    private final PitchRepository pitchRepository;
    private final RAGService ragService;

    @Tool(description = "Tìm kiếm sân bóng theo tên hoặc từ khoá (ví dụ: 'Sân 5A', 'Sân 5', 'Sân 7'). Trả về tên sân, giá thuê, số giờ còn trống và loại sân cho từng sân khớp kết quả.")
    public String searchPitchByName(@ToolParam(description = "Từ khoá hoặc tên sân cần tìm") String keyword) {
        log.info("Tool searchPitchByName called with keyword: {}", keyword);
        if (keyword == null || keyword.trim().isEmpty()) {
            return formatPitchList(pitchRepository.findAll());
        }

        List<Pitch> pitches = pitchRepository.findByNameContainingIgnoreCase(keyword.trim());
        if (pitches.isEmpty()) {
            // Nếu tìm theo tên không thấy, thử tìm theo loại sân
            pitches = pitchRepository.findByPitchTypeNameContainingIgnoreCase(keyword.trim());
        }

        if (pitches.isEmpty()) {
            return "Không tìm thấy sân bóng nào phù hợp với từ khoá: " + keyword;
        }

        return formatPitchList(pitches);
    }

    @Tool(description = "Tra cứu danh sách các sân bóng thuộc 1 loại sân cụ thể (ví dụ: 'Sân 5 người', 'Sân 7 người'). Trả về danh sách sân thuộc loại đó, mỗi sân kèm đầy đủ giá thuê và số giờ còn trống.")
    public String searchPitchByType(@ToolParam(description = "Tên loại sân (ví dụ: 'Sân 5 người', 'Sân 7 người')") String pitchTypeName) {
        log.info("Tool searchPitchByType called with pitchTypeName: {}", pitchTypeName);
        if (pitchTypeName == null || pitchTypeName.trim().isEmpty()) {
            return formatPitchList(pitchRepository.findAll());
        }

        List<Pitch> pitches = pitchRepository.findByPitchTypeNameContainingIgnoreCase(pitchTypeName.trim());
        if (pitches.isEmpty()) {
            // Thử tìm tất cả nếu tên loại không khớp chính xác
            pitches = pitchRepository.findAll();
        }

        return formatPitchList(pitches);
    }

    @Tool(description = "Nhận câu hỏi của khách về khu thể thao GoalZone (địa chỉ các cơ sở, giờ hoạt động, khung giờ vàng/thường, chính sách đặt sân & huỷ sân, tiền cọc, bảng giá tham khảo, phương thức thanh toán, FAQ). Trả về đoạn nội dung thông tin liên quan nhất từ vector store.")
    public String getSportsComplexInfo(@ToolParam(description = "Câu hỏi hoặc thắc mắc của khách về khu thể thao") String question) {
        log.info("Tool getSportsComplexInfo called with question: {}", question);
        return ragService.similaritySearch(question);
    }

    private String formatPitchList(List<Pitch> pitches) {
        if (pitches == null || pitches.isEmpty()) {
            return "Không có dữ liệu sân bóng.";
        }

        return pitches.stream().map(pitch -> String.format(
                "- Tên sân: %s | Loại sân: %s | Giá thuê: %,.0f VNĐ/giờ | Số giờ còn trống: %d giờ | Ghi chú: %s",
                pitch.getName(),
                pitch.getPitchType() != null ? pitch.getPitchType().getName() : "Chưa xác định",
                pitch.getPrice(),
                pitch.getStock() != null ? pitch.getStock() : 0,
                pitch.getDescription() != null ? pitch.getDescription() : "Không có"
        )).collect(Collectors.joining("\n"));
    }
}
