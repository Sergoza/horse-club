package ru.ssau.curswork.service;

import org.springframework.stereotype.Service;
import ru.ssau.curswork.dto.TrainerDto;
import ru.ssau.curswork.entity.Trainer;
import ru.ssau.curswork.repository.TrainerRepository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class TrainerService {

    private final TrainerRepository trainerRepository;

    public TrainerService(TrainerRepository trainerRepository) {
        this.trainerRepository = trainerRepository;
    }

    public TrainerDto createTrainer(TrainerDto dto) {
        Trainer trainer = toEntity(dto);
        Trainer saved = trainerRepository.save(trainer);
        return toDto(saved);
    }

    public Optional<TrainerDto> findById(Long id) {
        return trainerRepository.findById(id).map(this::toDto);
    }

    public List<TrainerDto> findAll() {
        return trainerRepository.findAll().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public TrainerDto updateTrainer(Long id, TrainerDto dto) {
        Trainer existing = trainerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Trainer not found with id: " + id));

        existing.setFio(dto.getFio());
        existing.setSpecialization(dto.getSpecialization());
        existing.setPhoneNumber(dto.getPhoneNumber());

        Trainer updated = trainerRepository.save(existing);
        return toDto(updated);
    }

    public void deleteTrainer(Long id) {
        trainerRepository.deleteById(id);
    }

    private TrainerDto toDto(Trainer trainer) {
        TrainerDto dto = new TrainerDto();
        dto.setId(trainer.getId());
        dto.setFio(trainer.getFio());
        dto.setSpecialization(trainer.getSpecialization());
        dto.setPhoneNumber(trainer.getPhoneNumber());
        return dto;
    }

    private Trainer toEntity(TrainerDto dto) {
        Trainer trainer = new Trainer();
        trainer.setFio(dto.getFio());
        trainer.setSpecialization(dto.getSpecialization());
        trainer.setPhoneNumber(dto.getPhoneNumber());
        return trainer;
    }
}