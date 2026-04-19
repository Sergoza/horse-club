package ru.ssau.curswork.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.ssau.curswork.entity.Horse;

public interface HorseRepository extends JpaRepository<Horse, Long> {
}