package org.example.hackathon_de04;

import org.example.hackathon_de04.service.DatabaseInitializeService;
import org.example.hackathon_de04.service.RAGService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class HackathonDe04Application implements CommandLineRunner {

    @Autowired
    private DatabaseInitializeService databaseInitializeService;

    @Autowired
    private RAGService ragService;

    public static void main(String[] args) {
        SpringApplication.run(HackathonDe04Application.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        databaseInitializeService.initializeDatabase();
        try {
            ragService.ingestStoreInfoIfEmpty();
        } catch (Exception e) {
            System.err.println("Could not run vector ingestion on startup: " + e.getMessage());
        }
    }
}

