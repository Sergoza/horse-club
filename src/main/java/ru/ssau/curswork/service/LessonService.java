package ru.ssau.curswork.service;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.ssau.curswork.dto.LessonDto;
import ru.ssau.curswork.entity.*;
import ru.ssau.curswork.repository.*;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
@Transactional
public class LessonService {

    private final LessonRepository lessonRepository;
    private final HorseRepository horseRepository;
    private final RiderRepository riderRepository;
    private final TrainerRepository trainerRepository;
    private final RouteRepository routeRepository;
    private final ServiceRepository serviceRepository;
    private final LessonRegistrationRepository registrationRepository;
    private final UserRepository userRepository;

    public LessonService(LessonRepository lessonRepository,
                         HorseRepository horseRepository,
                         RiderRepository riderRepository,
                         TrainerRepository trainerRepository,
                         RouteRepository routeRepository,
                         ServiceRepository serviceRepository,
                         LessonRegistrationRepository registrationRepository,
                         UserRepository userRepository) {
        this.lessonRepository = lessonRepository;
        this.horseRepository = horseRepository;
        this.riderRepository = riderRepository;
        this.trainerRepository = trainerRepository;
        this.routeRepository = routeRepository;
        this.serviceRepository = serviceRepository;
        this.registrationRepository = registrationRepository;
        this.userRepository = userRepository;
    }

    private User getCurrentUser() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    public LessonDto createLesson(LessonDto dto) {
        Set<Horse> horses = new HashSet<>(horseRepository.findAllById(dto.getHorseIds()));
        Set<Rider> riders = new HashSet<>(riderRepository.findAllById(dto.getRiderIds()));
        Set<Trainer> trainers = new HashSet<>(trainerRepository.findAllById(dto.getTrainerIds()));
        Route route = routeRepository.findById(dto.getRouteId())
                .orElseThrow(() -> new RuntimeException("Route not found"));
        ClubService service = serviceRepository.findById(dto.getServiceId())
                .orElseThrow(() -> new RuntimeException("Service not found"));

        Lesson lesson = new Lesson();
        lesson.setName(dto.getName());
        lesson.setHorses(horses);
        lesson.setRiders(riders);
        lesson.setTrainers(trainers);
        lesson.setRoute(route);
        lesson.setService(service);
        lesson.setDateTime(dto.getDateTime());
        lesson.setStatus(dto.getStatus() != null ? dto.getStatus() : LessonStatus.SCHEDULED);
        lesson.setCapacity(dto.getCapacity() != null ? dto.getCapacity() : 10);
        lesson.setRegisteredCount(0);

        Lesson saved = lessonRepository.save(lesson);
        return toDto(saved);
    }

    public LessonDto updateLesson(Long id, LessonDto dto) {
        Lesson existing = lessonRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Lesson not found"));

        if (dto.getName() != null) existing.setName(dto.getName());
        if (dto.getHorseIds() != null) {
            Set<Horse> horses = new HashSet<>(horseRepository.findAllById(dto.getHorseIds()));
            existing.setHorses(horses);
        }
        if (dto.getRiderIds() != null) {
            Set<Rider> riders = new HashSet<>(riderRepository.findAllById(dto.getRiderIds()));
            existing.setRiders(riders);
        }
        if (dto.getTrainerIds() != null) {
            Set<Trainer> trainers = new HashSet<>(trainerRepository.findAllById(dto.getTrainerIds()));
            existing.setTrainers(trainers);
        }
        if (dto.getRouteId() != null) {
            Route route = routeRepository.findById(dto.getRouteId())
                    .orElseThrow(() -> new RuntimeException("Route not found"));
            existing.setRoute(route);
        }
        if (dto.getServiceId() != null) {
            ClubService service = serviceRepository.findById(dto.getServiceId())
                    .orElseThrow(() -> new RuntimeException("Service not found"));
            existing.setService(service);
        }
        if (dto.getDateTime() != null) existing.setDateTime(dto.getDateTime());
        if (dto.getStatus() != null) existing.setStatus(dto.getStatus());
        if (dto.getCapacity() != null) existing.setCapacity(dto.getCapacity());

        Lesson updated = lessonRepository.save(existing);
        return toDto(updated);
    }

    public void deleteLesson(Long id) {
        lessonRepository.deleteById(id);
    }

    public Optional<LessonDto> findById(Long id) {
        return lessonRepository.findById(id).map(this::toDto);
    }

    public List<LessonDto> findAll() {
        User currentUser = getCurrentUser();
        return lessonRepository.findAll().stream()
                .map(lesson -> toDto(lesson, currentUser))
                .collect(Collectors.toList());
    }

    public List<LessonDto> findByDateRange(LocalDateTime from, LocalDateTime to) {
        User currentUser = getCurrentUser();
        return lessonRepository.findByDateTimeBetween(from, to).stream()
                .map(lesson -> toDto(lesson, currentUser))
                .collect(Collectors.toList());
    }

    public void registerForLesson(Long lessonId) {
        User user = getCurrentUser();
        Lesson lesson = lessonRepository.findById(lessonId)
                .orElseThrow(() -> new RuntimeException("Lesson not found"));
        if (lesson.getCapacity() <= lesson.getRegisteredCount()) {
            throw new RuntimeException("No available seats");
        }
        if (registrationRepository.findByLessonAndUser(lesson, user).isPresent()) {
            throw new RuntimeException("Already registered");
        }
        LessonRegistration registration = new LessonRegistration();
        registration.setLesson(lesson);
        registration.setUser(user);
        registrationRepository.save(registration);
        lesson.setRegisteredCount(lesson.getRegisteredCount() + 1);
        lessonRepository.save(lesson);
    }

    public void cancelRegistration(Long lessonId) {
        User user = getCurrentUser();
        Lesson lesson = lessonRepository.findById(lessonId)
                .orElseThrow(() -> new RuntimeException("Lesson not found"));
        LessonRegistration registration = registrationRepository.findByLessonAndUser(lesson, user)
                .orElseThrow(() -> new RuntimeException("You are not registered for this lesson"));
        registrationRepository.delete(registration);
        lesson.setRegisteredCount(lesson.getRegisteredCount() - 1);
        lessonRepository.save(lesson);
    }

    private LessonDto toDto(Lesson lesson) {
        User currentUser = getCurrentUser();
        return toDto(lesson, currentUser);
    }

    private LessonDto toDto(Lesson lesson, User currentUser) {
        LessonDto dto = new LessonDto();
        dto.setId(lesson.getId());
        dto.setName(lesson.getName());
        dto.setHorseIds(lesson.getHorses().stream().map(Horse::getId).collect(Collectors.toSet()));
        dto.setRiderIds(lesson.getRiders().stream().map(Rider::getId).collect(Collectors.toSet()));
        dto.setTrainerIds(lesson.getTrainers().stream().map(Trainer::getId).collect(Collectors.toSet()));
        dto.setRouteId(lesson.getRoute().getId());
        dto.setServiceId(lesson.getService().getId());
        dto.setDateTime(lesson.getDateTime());
        dto.setStatus(lesson.getStatus());
        dto.setCapacity(lesson.getCapacity());
        dto.setRegisteredCount(lesson.getRegisteredCount());

        boolean registered = registrationRepository.findByLessonAndUser(lesson, currentUser).isPresent();
        dto.setRegisteredByCurrentUser(registered);
        return dto;
    }
}