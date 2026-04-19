package ru.ssau.curswork.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ru.ssau.curswork.entity.Lesson;
import ru.ssau.curswork.entity.LessonStatus;

import java.time.LocalDateTime;
import java.util.List;

public interface LessonRepository extends JpaRepository<Lesson, Long> {

    @Query("SELECT l FROM Lesson l WHERE l.dateTime BETWEEN :from AND :to")
    List<Lesson> findByDateTimeBetween(@Param("from") LocalDateTime from, @Param("to") LocalDateTime to);

    @Query("SELECT COUNT(l) FROM Lesson l WHERE l.status = :status")
    long countByStatus(@Param("status") LessonStatus status);

    
}