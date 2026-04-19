package ru.ssau.curswork.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.ssau.curswork.entity.Role;
import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByName(String name);
}