package org.example.hackathon_de04.repository;

import org.example.hackathon_de04.model.entity.PitchBooking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PitchBookingRepository extends JpaRepository<PitchBooking, Long> {
}
