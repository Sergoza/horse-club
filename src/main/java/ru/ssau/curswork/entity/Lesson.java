package ru.ssau.curswork.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "lesson")
public class Lesson {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "lesson_id")
    private Long id;

    @Column(name = "lesson_name")
    private String name;

    @ManyToMany
    @JoinTable(
            name = "lesson_horses",
            joinColumns = @JoinColumn(name = "lesson_id"),
            inverseJoinColumns = @JoinColumn(name = "horse_id")
    )
    private Set<Horse> horses = new HashSet<>();

    @ManyToMany
    @JoinTable(
            name = "lesson_riders",
            joinColumns = @JoinColumn(name = "lesson_id"),
            inverseJoinColumns = @JoinColumn(name = "rider_id")
    )
    private Set<Rider> riders = new HashSet<>();

    @ManyToMany
    @JoinTable(
            name = "lesson_trainers",
            joinColumns = @JoinColumn(name = "lesson_id"),
            inverseJoinColumns = @JoinColumn(name = "trainer_id")
    )
    private Set<Trainer> trainers = new HashSet<>();

    @ManyToOne
    @JoinColumn(name = "route_id", nullable = false)
    private Route route;

    @ManyToOne
    @JoinColumn(name = "service_id", nullable = false)
    private ClubService service;

    @Column(name = "date_time", nullable = false)
    private LocalDateTime dateTime;

    @Column(name = "lesson_status", nullable = false)
    @Enumerated(EnumType.STRING)
    private LessonStatus status;

    @Column(name = "capacity")
    private Integer capacity = 10;   // количество мест

    @Column(name = "registered_count")
    private Integer registeredCount = 0;   // записалось

    @OneToMany(mappedBy = "lesson", cascade = CascadeType.ALL)
    private Set<LessonRegistration> registrations = new HashSet<>();

    // геттеры и сеттеры
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Set<Horse> getHorses() { return horses; }
    public void setHorses(Set<Horse> horses) { this.horses = horses; }

    public Set<Rider> getRiders() { return riders; }
    public void setRiders(Set<Rider> riders) { this.riders = riders; }

    public Set<Trainer> getTrainers() { return trainers; }
    public void setTrainers(Set<Trainer> trainers) { this.trainers = trainers; }

    public Route getRoute() { return route; }
    public void setRoute(Route route) { this.route = route; }

    public ClubService getService() { return service; }
    public void setService(ClubService service) { this.service = service; }

    public LocalDateTime getDateTime() { return dateTime; }
    public void setDateTime(LocalDateTime dateTime) { this.dateTime = dateTime; }

    public LessonStatus getStatus() { return status; }
    public void setStatus(LessonStatus status) { this.status = status; }

    public Integer getCapacity() { return capacity; }
    public void setCapacity(Integer capacity) { this.capacity = capacity; }

    public Integer getRegisteredCount() { return registeredCount; }
    public void setRegisteredCount(Integer registeredCount) { this.registeredCount = registeredCount; }

    public Set<LessonRegistration> getRegistrations() { return registrations; }
    public void setRegistrations(Set<LessonRegistration> registrations) { this.registrations = registrations; }
}