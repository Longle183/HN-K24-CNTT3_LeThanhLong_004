package org.example.hackathon_de04.repository;

import org.example.hackathon_de04.model.entity.Pitch;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PitchRepository extends JpaRepository<Pitch, Long> {
    List<Pitch> findByNameContainingIgnoreCase(String keyword);
    List<Pitch> findByPitchTypeNameContainingIgnoreCase(String pitchTypeName);
}

