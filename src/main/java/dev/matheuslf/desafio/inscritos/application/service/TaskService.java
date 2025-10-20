package dev.matheuslf.desafio.inscritos.application.service;

import dev.matheuslf.desafio.inscritos.application.usecase.TaskUseCase;
import dev.matheuslf.desafio.inscritos.domain.model.Project;
import dev.matheuslf.desafio.inscritos.domain.model.Task;
import dev.matheuslf.desafio.inscritos.domain.model.enums.Status;
import dev.matheuslf.desafio.inscritos.domain.repository.ProjectRepository;
import dev.matheuslf.desafio.inscritos.domain.repository.TaskRepository;
import dev.matheuslf.desafio.inscritos.domain.repository.especification.TaskEspecification;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService implements TaskUseCase {

    private final TaskRepository taskRepository;
    private final ProjectRepository projectRepository;

    public TaskService(TaskRepository taskRepository, ProjectRepository projectRepository) {
        this.taskRepository = taskRepository;
        this.projectRepository = projectRepository;
    }

    @Override
    public Task save(Task task) {
        Project project = findProjectById(task.getProjectId().getId());
        task.setActive(true);
        task.setProjectId(project);
        return taskRepository.save(task);
    }

    @Override
    public List<Task> findTasksWithOptionalsFilters(String status, String priority, Long projectId) {
        Specification<Task> specification = Specification.allOf(
                TaskEspecification.isActive(),
                TaskEspecification.withStatus(status),
                TaskEspecification.withPriority(priority),
                TaskEspecification.withId(projectId)
        );

        return taskRepository.findAll(specification);
    }

    @Override
    public Task updateOnlyTaskStatus(Long id, String status) {
        Task task = findTaskById(id);
        task.setStatusEnum(Status.valueOf(status));
        taskRepository.save(task);
        return task;
    }

    @Override
    public void deleteTaskById(Long id) {
        Task task = findTaskById(id);
        task.setActive(false);
        taskRepository.save(task);
    }

    private Task findTaskById(Long id) {
        return taskRepository.findById(id).orElseThrow();
    }

    private Project findProjectById(Long id) {
        return projectRepository.findById(id).orElseThrow();
    }
}
