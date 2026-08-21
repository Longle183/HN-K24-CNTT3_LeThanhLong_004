package org.example.hackathon_de04.repository;

import org.example.hackathon_de04.model.entity.BookingHour;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookingHourRepository extends JpaRepository<BookingHour, Long> {
}
