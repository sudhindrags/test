package com.ifmpmt.backend.repository;

import com.ifmpmt.backend.model.Project;
import com.ifmpmt.backend.model.Task;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;

public interface TaskRepository extends JpaRepository<Task, Long> {
    Page<Task> findByProjectAndDueDateBetween(Project project, LocalDate start, LocalDate end, Pageable pageable);
    Page<Task> findByProject(Project project, Pageable pageable);
}
