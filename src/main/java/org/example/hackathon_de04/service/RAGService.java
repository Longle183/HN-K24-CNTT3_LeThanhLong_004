package org.example.hackathon_de04.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.document.Document;
import org.springframework.ai.reader.tika.TikaDocumentReader;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.core.io.ClassPathResource;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class RAGService {

    private final VectorStore vectorStore;
    private final JdbcTemplate jdbcTemplate;

    /**
     * Nạp dữ liệu file PDF thông tin khu thể thao vào VectorStore (Supabase vector_store).
     * Chỉ nạp 1 lần nếu bảng vector_store trống.
     */
    public boolean ingestStoreInfoIfEmpty() {
        try {
            Integer count = jdbcTemplate.queryForObject("SELECT count(*) FROM vector_store", Integer.class);
            if (count != null && count > 0) {
                log.info("Vector store already contains data ({} rows). Skip ingestion.", count);
                return false;
            }
        } catch (Exception e) {
            log.warn("Could not check vector_store row count (table might be empty or missing). Proceeding with ingestion.", e);
        }

        log.info("Starting to ingest GoalZone PDF info into VectorStore...");
        try {
            ClassPathResource pdfResource = new ClassPathResource("De04_GoalZone_ThongTin.pdf");
            TikaDocumentReader tikaReader = new TikaDocumentReader(pdfResource);
            List<Document> documents = tikaReader.get();

            // Chiến lược Chunking: TokenTextSplitter với chunkSize=400, minChunkSizeChars=100, minChunkLengthToEmbed=5, maxNumChunks=1000
            TokenTextSplitter textSplitter = new TokenTextSplitter(400, 100, 5, 1000, true, List.of());
            List<Document> chunks = textSplitter.apply(documents);


            vectorStore.accept(chunks);
            log.info("GoalZone PDF info successfully ingested into vector_store (Total chunks: {}).", chunks.size());
            return true;
        } catch (Exception e) {
            log.error("Error during PDF vector ingestion: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to ingest PDF into VectorStore", e);
        }
    }

    /**
     * Tra cứu đoạn thông tin liên quan nhất từ VectorStore theo câu hỏi.
     */
    public String similaritySearch(String question) {
        try {
            List<Document> results = vectorStore.similaritySearch(
                    SearchRequest.builder()
                            .query(question)
                            .topK(3)
                            .build()
            );

            if (results.isEmpty()) {
                return "Không tìm thấy thông tin phù hợp trong cơ sở dữ liệu khu thể thao.";
            }

            return results.stream()
                    .map(Document::getText)
                    .collect(Collectors.joining("\n\n---\n\n"));
        } catch (Exception e) {
            log.error("Error during similarity search: {}", e.getMessage(), e);
            return "Đã xảy ra lỗi khi tra cứu thông tin khu thể thao.";
        }
    }
}

