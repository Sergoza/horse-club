package ru.ssau.curswork.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.ssau.curswork.entity.Route;

public interface RouteRepository extends JpaRepository<Route, Long> {
}