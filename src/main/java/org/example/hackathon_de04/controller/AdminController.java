package org.example.hackathon_de04.controller;

import lombok.RequiredArgsConstructor;
import org.example.hackathon_de04.service.RAGService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/admin")
@RequiredArgsConstructor
public class AdminController {

    private final RAGService ragService;

    @PostMapping("/ingest-store-info")
    public ResponseEntity<?> ingestStoreInfo() {
        boolean ingested = ragService.ingestStoreInfoIfEmpty();
        if (ingested) {
            return ResponseEntity.ok(Map.of("message", "Nạp dữ liệu PDF vào vector_store thành công!"));
        } else {
            return ResponseEntity.ok(Map.of("message", "Dữ liệu đã tồn tại trong vector_store. Đã bỏ qua việc nạp lặp lại."));
        }
    }
}
