package com.ifmpmt.backend;

import com.ifmpmt.backend.model.Project;
import com.ifmpmt.backend.model.Task;
import com.ifmpmt.backend.repository.ProjectRepository;
import com.ifmpmt.backend.repository.TaskRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.LocalDate;

@SpringBootApplication
public class BackendApplication {

	public static void main(String[] args) {
		SpringApplication.run(BackendApplication.class, args);
	}

	@Bean
	CommandLineRunner loadSample(ProjectRepository projectRepository, TaskRepository taskRepository) {
		return args -> {
			Project a = new Project(null, "Project A");
			Project b = new Project(null, "Project B");
			projectRepository.save(a);
			projectRepository.save(b);
			taskRepository.save(new Task(null, "Design Database Schema", 2, LocalDate.now().plusDays(3), "alice@example.com", Task.Status.PENDING, a));
			taskRepository.save(new Task(null, "Implement Auth", 1, LocalDate.now().plusDays(1), "bob@example.com", Task.Status.IN_PROGRESS, a));
			taskRepository.save(new Task(null, "Write Tests", 4, LocalDate.now().plusDays(7), "carol@example.com", Task.Status.PENDING, b));
			taskRepository.save(new Task(null, "Create Landing Page", 3, LocalDate.now().plusDays(2), "dave@example.com", Task.Status.PENDING, a));

			// more sample tasks to demonstrate pagination & calendar
			for (int i = 0; i < 25; i++) {
				taskRepository.save(
					new Task(
						null,
						"Task " + i,
						(i % 5) + 1,
						LocalDate.now().plusDays(i % 10),
						"user" + i + "@example.com",
						Task.Status.PENDING,
						i % 2 == 0 ? a : b
					)
				);
			}
		};
	}
}
