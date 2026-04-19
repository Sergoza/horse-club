package ru.ssau.curswork.service;
import ru.ssau.curswork.entity.ClubService;
import org.springframework.stereotype.Service;
import ru.ssau.curswork.dto.ClubServiceDto;

import ru.ssau.curswork.repository.ServiceRepository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ClubServiceService {

    private final ServiceRepository serviceRepository;

    public ClubServiceService(ServiceRepository serviceRepository) {
        this.serviceRepository = serviceRepository;
    }

    public ClubServiceDto createService(ClubServiceDto dto) {
        ClubService service = toEntity(dto);
        ClubService saved = serviceRepository.save(service);
        return toDto(saved);
    }

    public Optional<ClubServiceDto> findById(Long id) {
        return serviceRepository.findById(id).map(this::toDto);
    }

    public List<ClubServiceDto> findAll() {
        return serviceRepository.findAll().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public ClubServiceDto updateService(Long id, ClubServiceDto dto) {
        ClubService existing = serviceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Service not found with id: " + id));

        existing.setName(dto.getName());
        existing.setPrice(dto.getPrice());
        existing.setDuration(dto.getDuration());

        ClubService updated = serviceRepository.save(existing);
        return toDto(updated);
    }

    public void deleteService(Long id) {
        serviceRepository.deleteById(id);
    }

    private ClubServiceDto toDto(ClubService service) {
        ClubServiceDto dto = new ClubServiceDto();
        dto.setId(service.getId());
        dto.setName(service.getName());
        dto.setPrice(service.getPrice());
        dto.setDuration(service.getDuration());
        return dto;
    }

    private ClubService toEntity(ClubServiceDto dto) {
        ClubService service = new ClubService();
        service.setName(dto.getName());
        service.setPrice(dto.getPrice());
        service.setDuration(dto.getDuration());
        return service;
    }
}