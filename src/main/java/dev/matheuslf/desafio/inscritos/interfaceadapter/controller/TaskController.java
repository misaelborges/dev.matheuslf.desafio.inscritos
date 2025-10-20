package dev.matheuslf.desafio.inscritos.interfaceadapter.controller;

import dev.matheuslf.desafio.inscritos.application.service.TaskService;
import dev.matheuslf.desafio.inscritos.domain.model.Task;
import dev.matheuslf.desafio.inscritos.interfaceadapter.dto.TaskRequestDTO;
import dev.matheuslf.desafio.inscritos.interfaceadapter.dto.TaskResponseDTO;
import dev.matheuslf.desafio.inscritos.interfaceadapter.dto.TaskResumoResponseDTO;
import dev.matheuslf.desafio.inscritos.interfaceadapter.dto.UpdateStatusDTO;
import dev.matheuslf.desafio.inscritos.interfaceadapter.mapper.TaskMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService taskService;
    private final TaskMapper taskMapper;

    public TaskController(TaskService taskService, TaskMapper taskMapper) {
        this.taskService = taskService;
        this.taskMapper = taskMapper;
    }

    @PostMapping
    public ResponseEntity<TaskResponseDTO> save(@RequestBody TaskRequestDTO taskRequestDTO) {
        Task task = taskService.save(taskMapper.toEntity(taskRequestDTO));
        TaskResponseDTO taskResponseDTO = taskMapper.toResponse(task);
        return ResponseEntity.ok(taskResponseDTO);
    }

    @GetMapping
    public ResponseEntity<List<TaskResumoResponseDTO>> findTasksWithOptionalsFilters(
                                                                        @RequestParam(required = false) String status,
                                                                        @RequestParam(required = false) String priority,
                                                                        @RequestParam(required = false) Long projectId) {
        List<Task> tasks = taskService.findTasksWithOptionalsFilters(status, priority, projectId);
        List<TaskResumoResponseDTO> taskResponseDTOS = taskMapper.toListResumoResponse(tasks);
        return ResponseEntity.ok(taskResponseDTOS);
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<TaskResponseDTO> updateOnlyTaskStatus(@PathVariable Long id, @RequestBody UpdateStatusDTO status) {
        Task task = taskService.updateOnlyTaskStatus(id, status.getStatus());
        TaskResponseDTO taskResponseDTO = taskMapper.toResponse(task);
        return ResponseEntity.ok(taskResponseDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteTaskById(@PathVariable Long id) {
        taskService.deleteTaskById(id);
        return ResponseEntity.noContent().build();
    }
}
