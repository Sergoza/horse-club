package ru.ssau.curswork.service;

import org.springframework.stereotype.Service;
import ru.ssau.curswork.dto.RouteDto;
import ru.ssau.curswork.entity.Route;
import ru.ssau.curswork.repository.RouteRepository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class RouteService {

    private final RouteRepository routeRepository;

    public RouteService(RouteRepository routeRepository) {
        this.routeRepository = routeRepository;
    }

    public RouteDto createRoute(RouteDto dto) {
        Route route = toEntity(dto);
        Route saved = routeRepository.save(route);
        return toDto(saved);
    }

    public Optional<RouteDto> findById(Long id) {
        return routeRepository.findById(id).map(this::toDto);
    }

    public List<RouteDto> findAll() {
        return routeRepository.findAll().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public RouteDto updateRoute(Long id, RouteDto dto) {
        Route existing = routeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Route not found with id: " + id));

        existing.setName(dto.getName());
        existing.setDistance(dto.getDistance());
        existing.setDifficulty(dto.getDifficulty());

        Route updated = routeRepository.save(existing);
        return toDto(updated);
    }

    public void deleteRoute(Long id) {
        routeRepository.deleteById(id);
    }

    private RouteDto toDto(Route route) {
        RouteDto dto = new RouteDto();
        dto.setId(route.getId());
        dto.setName(route.getName());
        dto.setDistance(route.getDistance());
        dto.setDifficulty(route.getDifficulty());
        return dto;
    }

    private Route toEntity(RouteDto dto) {
        Route route = new Route();
        route.setName(dto.getName());
        route.setDistance(dto.getDistance());
        route.setDifficulty(dto.getDifficulty());
        return route;
    }
}