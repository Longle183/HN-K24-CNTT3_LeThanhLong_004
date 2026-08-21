package org.example.hackathon_de04.controller;

import org.example.hackathon_de04.model.entity.Pitch;
import org.example.hackathon_de04.repository.PitchRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.NoSuchElementException;

@RestController
@RequestMapping("/api/pitchs")
public class PitchController {

    private final PitchRepository pitchRepository;

    public PitchController(PitchRepository pitchRepository) {
        this.pitchRepository = pitchRepository;
    }

    @GetMapping
    public List<Pitch> getAllPitchs() {
        return pitchRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pitch> getPitchById(@PathVariable Long id) {
        Pitch pitch = pitchRepository.findById(id).orElseThrow(() -> new NoSuchElementException("Không tìm thấy sản phẩm"));
        return ResponseEntity.ok(pitch);
    }
}
