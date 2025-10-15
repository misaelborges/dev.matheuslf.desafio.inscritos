package dev.matheuslf.desafio.inscritos.interfaceadapter.dto;

import dev.matheuslf.desafio.inscritos.domain.model.Project;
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
    private LocalDate localDate;
    private Project projectId;

    public TaskRequestDTO() {
    }

    public TaskRequestDTO(String title, String description, Status statusEnum, Priority priorityEnum, LocalDate localDate, Project projectId) {
        this.title = title;
        this.description = description;
        this.statusEnum = statusEnum;
        this.priorityEnum = priorityEnum;
        this.localDate = localDate;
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

    public LocalDate getLocalDate() {
        return localDate;
    }

    public void setLocalDate(LocalDate localDate) {
        this.localDate = localDate;
    }

    public Project getProjectId() {
        return projectId;
    }

    public void setProjectId(Project projectId) {
        this.projectId = projectId;
    }
}
