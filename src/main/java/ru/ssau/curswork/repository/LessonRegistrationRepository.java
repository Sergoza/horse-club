package ru.ssau.curswork.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.ssau.curswork.entity.LessonRegistration;
import ru.ssau.curswork.entity.Lesson;
import ru.ssau.curswork.entity.User;
import java.util.Optional;

public interface LessonRegistrationRepository extends JpaRepository<LessonRegistration, Long> {
    Optional<LessonRegistration> findByLessonAndUser(Lesson lesson, User user);
    long countByLesson(Lesson lesson);
}