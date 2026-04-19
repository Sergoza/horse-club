package ru.ssau.curswork.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.ssau.curswork.entity.Rider;

public interface RiderRepository extends JpaRepository<Rider, Long> {
}