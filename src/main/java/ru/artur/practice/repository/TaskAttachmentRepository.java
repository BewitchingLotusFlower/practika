package ru.artur.practice.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import ru.artur.practice.entity.TaskAttachment;

public interface TaskAttachmentRepository extends JpaRepository<TaskAttachment, Long> {}