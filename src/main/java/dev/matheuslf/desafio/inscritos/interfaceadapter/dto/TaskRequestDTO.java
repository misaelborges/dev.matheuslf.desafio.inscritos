package dev.matheuslf.desafio.inscritos.interfaceadapter.dto;

import dev.matheuslf.desafio.inscritos.domain.model.enums.Priority;
import dev.matheuslf.desafio.inscritos.domain.model.enums.Status;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public class TaskRequestDTO {

    @NotBlank(message = "Título é obrigatório")
    @Size(min = 5, max = 150)
    private String title;
    private String description;
    private Status statusEnum;
    private Priority priorityEnum;
    private LocalDate dueDate;
    private Long projectId;

    public TaskRequestDTO() {
    }

    public TaskRequestDTO(String title, String description, Status statusEnum, Priority priorityEnum, LocalDate dueDate, Long projectId) {
        this.title = title;
        this.description = description;
        this.statusEnum = statusEnum;
        this.priorityEnum = priorityEnum;
        this.dueDate = dueDate;
        this.projectId = projectId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Status getStatusEnum() {
        return statusEnum;
    }

    public void setStatusEnum(Status statusEnum) {
        this.statusEnum = statusEnum;
    }

    public Priority getPriorityEnum() {
        return priorityEnum;
    }

    public void setPriorityEnum(Priority priorityEnum) {
        this.priorityEnum = priorityEnum;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public Long getProjectId() {
        return projectId;
    }

    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }
}
