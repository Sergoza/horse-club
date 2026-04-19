package ru.ssau.curswork.dto;

import ru.ssau.curswork.entity.LessonStatus;
import java.time.LocalDateTime;
import java.util.Set;

public class LessonDto {
    private Long id;
    private String name;
    private Set<Long> horseIds;
    private Set<Long> riderIds;
    private Set<Long> trainerIds;
    private Long routeId;
    private Long serviceId;
    private LocalDateTime dateTime;
    private LessonStatus status;
    private Integer capacity;
    private Integer registeredCount;
    private Boolean registeredByCurrentUser; // новое поле

    // геттеры и сеттеры
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Set<Long> getHorseIds() { return horseIds; }
    public void setHorseIds(Set<Long> horseIds) { this.horseIds = horseIds; }

    public Set<Long> getRiderIds() { return riderIds; }
    public void setRiderIds(Set<Long> riderIds) { this.riderIds = riderIds; }

    public Set<Long> getTrainerIds() { return trainerIds; }
    public void setTrainerIds(Set<Long> trainerIds) { this.trainerIds = trainerIds; }

    public Long getRouteId() { return routeId; }
    public void setRouteId(Long routeId) { this.routeId = routeId; }

    public Long getServiceId() { return serviceId; }
    public void setServiceId(Long serviceId) { this.serviceId = serviceId; }

    public LocalDateTime getDateTime() { return dateTime; }
    public void setDateTime(LocalDateTime dateTime) { this.dateTime = dateTime; }

    public LessonStatus getStatus() { return status; }
    public void setStatus(LessonStatus status) { this.status = status; }

    public Integer getCapacity() { return capacity; }
    public void setCapacity(Integer capacity) { this.capacity = capacity; }

    public Integer getRegisteredCount() { return registeredCount; }
    public void setRegisteredCount(Integer registeredCount) { this.registeredCount = registeredCount; }

    public Boolean getRegisteredByCurrentUser() { return registeredByCurrentUser; }
    public void setRegisteredByCurrentUser(Boolean registeredByCurrentUser) { this.registeredByCurrentUser = registeredByCurrentUser; }
}