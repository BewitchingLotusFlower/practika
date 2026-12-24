package ru.artur.practice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.artur.practice.entity.TaskHistory;

public interface TaskHistoryRepository extends JpaRepository<TaskHistory, Long> {
}