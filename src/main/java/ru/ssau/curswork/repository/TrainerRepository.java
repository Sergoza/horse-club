package ru.ssau.curswork.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.ssau.curswork.entity.Trainer;

public interface TrainerRepository extends JpaRepository<Trainer, Long> {
}