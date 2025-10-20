package dev.matheuslf.desafio.inscritos.interfaceadapter.dto;

import dev.matheuslf.desafio.inscritos.domain.model.Project;
import dev.matheuslf.desafio.inscritos.domain.model.enums.Priority;
import dev.matheuslf.desafio.inscritos.domain.model.enums.Status;

import java.time.LocalDate;

public class TaskResponseDTO {

    private Long id;
    private String title;
    private String description;
    private Status statusEnum;
    private Priority priorityEnum;
    private LocalDate dueDate;
    private Project projectId;

    public TaskResponseDTO() {
    }

    public TaskResponseDTO(Long id, String title, String description, Status statusEnum, Priority priorityEnum, LocalDate dueDate, Project projectId) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.statusEnum = statusEnum;
        this.priorityEnum = priorityEnum;
        this.dueDate = dueDate;
        this.projectId = projectId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public Project getProjectId() {
        return projectId;
    }

    public void setProjectId(Project projectId) {
        this.projectId = projectId;
    }
}
