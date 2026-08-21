package org.example.hackathon_de04.config;

import org.example.hackathon_de04.tools.PitchTools;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.InMemoryChatMemoryRepository;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ChatConfig {

    @Bean
    public ChatMemory chatMemory() {
        return MessageWindowChatMemory.builder()
                .chatMemoryRepository(new InMemoryChatMemoryRepository())
                .maxMessages(10)
                .build();
    }

    @Bean
    public ChatClient chatClient(ChatClient.Builder chatClientBuilder, PitchTools pitchTools) {
        return chatClientBuilder
                .defaultSystem("""
                        Bạn là trợ lý AI thông minh của khu thể thao GoalZone Sports Complex.
                        Nhiệm vụ của bạn là hỗ trợ khách hàng tìm kiếm sân bóng, tra cứu số giờ còn trống, tư vấn loại sân, giá thuê và cung cấp các thông tin chung (địa chỉ cơ sở, giờ mở cửa, khung giờ vàng/thường, chính sách đặt/hủy sân, tiền cọc, thanh toán...).
                        
                        Hãy luôn tự động gọi các Tool được cung cấp để tra cứu dữ liệu thực tế trước khi trả lời.
                        """)
                .defaultAdvisors(
                        MessageChatMemoryAdvisor.builder(chatMemory()).build()
                )
                .defaultTools(pitchTools)
                .build();
    }
}

