package ru.artur.practice.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import ru.artur.practice.entity.Role;
import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByCode(String code);
}