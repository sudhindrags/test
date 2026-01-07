package com.ifmpmt.backend.repository;

import com.ifmpmt.backend.model.Project;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectRepository extends JpaRepository<Project, Long> { }
