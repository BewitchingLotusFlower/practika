package ru.artur.practice.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import ru.artur.practice.entity.Task;
import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByStatus_CompletedFalse();
    List<Task> findByStatus_CompletedTrue();
}