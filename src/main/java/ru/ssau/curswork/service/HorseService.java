package ru.ssau.curswork.service;

import org.springframework.stereotype.Service;
import ru.ssau.curswork.dto.HorseDto;
import ru.ssau.curswork.entity.Horse;
import ru.ssau.curswork.repository.HorseRepository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class HorseService {

    private final HorseRepository horseRepository;

    public HorseService(HorseRepository horseRepository) {
        this.horseRepository = horseRepository;
    }

    public HorseDto createHorse(HorseDto dto) {
        Horse horse = toEntity(dto);
        Horse saved = horseRepository.save(horse);
        return toDto(saved);
    }

    public Optional<HorseDto> findById(Long id) {
        return horseRepository.findById(id).map(this::toDto);
    }

    public List<HorseDto> findAll() {
        return horseRepository.findAll().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public HorseDto updateHorse(Long id, HorseDto dto) {
        Horse existing = horseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Horse not found with id: " + id));

        existing.setName(dto.getName());
        existing.setBreed(dto.getBreed());
        existing.setAge(dto.getAge());
        existing.setWeight(dto.getWeight());

        Horse updated = horseRepository.save(existing);
        return toDto(updated);
    }

    public void deleteHorse(Long id) {
        horseRepository.deleteById(id);
    }


    private HorseDto toDto(Horse horse) {
        HorseDto dto = new HorseDto();
        dto.setId(horse.getId());
        dto.setName(horse.getName());
        dto.setBreed(horse.getBreed());
        dto.setAge(horse.getAge());
        dto.setWeight(horse.getWeight());
        return dto;
    }


    private Horse toEntity(HorseDto dto) {
        Horse horse = new Horse();
        horse.setName(dto.getName());
        horse.setBreed(dto.getBreed());
        horse.setAge(dto.getAge());
        horse.setWeight(dto.getWeight());
        return horse;
    }
}