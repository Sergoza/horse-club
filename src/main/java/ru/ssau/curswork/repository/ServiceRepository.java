package ru.ssau.curswork.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.ssau.curswork.entity.ClubService;


public interface ServiceRepository extends JpaRepository<ClubService, Long> {
}