package ru.ssau.curswork.service;

import org.springframework.stereotype.Service;
import ru.ssau.curswork.dto.RiderDto;
import ru.ssau.curswork.entity.Rider;
import ru.ssau.curswork.repository.RiderRepository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class RiderService {

    private final RiderRepository riderRepository;

    public RiderService(RiderRepository riderRepository) {
        this.riderRepository = riderRepository;
    }

    public RiderDto createRider(RiderDto dto) {
        Rider rider = toEntity(dto);
        Rider saved = riderRepository.save(rider);
        return toDto(saved);
    }

    public Optional<RiderDto> findById(Long id) {
        return riderRepository.findById(id).map(this::toDto);
    }

    public List<RiderDto> findAll() {
        return riderRepository.findAll().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public RiderDto updateRider(Long id, RiderDto dto) {
        Rider existing = riderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Rider not found with id: " + id));

        existing.setFio(dto.getFio());
        existing.setExperience(dto.getExperience());
        existing.setPhoneNumber(dto.getPhoneNumber());

        Rider updated = riderRepository.save(existing);
        return toDto(updated);
    }

    public void deleteRider(Long id) {
        riderRepository.deleteById(id);
    }

    private RiderDto toDto(Rider rider) {
        RiderDto dto = new RiderDto();
        dto.setId(rider.getId());
        dto.setFio(rider.getFio());
        dto.setExperience(rider.getExperience());
        dto.setPhoneNumber(rider.getPhoneNumber());
        return dto;
    }

    private Rider toEntity(RiderDto dto) {
        Rider rider = new Rider();
        rider.setFio(dto.getFio());
        rider.setExperience(dto.getExperience());
        rider.setPhoneNumber(dto.getPhoneNumber());
        return rider;
    }
}