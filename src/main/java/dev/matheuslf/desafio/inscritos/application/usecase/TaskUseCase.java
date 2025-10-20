package dev.matheuslf.desafio.inscritos.application.usecase;

import dev.matheuslf.desafio.inscritos.domain.model.Task;
import dev.matheuslf.desafio.inscritos.domain.model.enums.Status;

import java.util.List;

public interface TaskUseCase {

    Task save(Task task);
    List<Task> findTasksWithOptionalsFilters(String status, String priority, Long projectId);
    Task updateOnlyTaskStatus(Long id, String status);
    void deleteTaskById(Long id);
}
