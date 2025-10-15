package dev.matheuslf.desafio.inscritos.interfaceadapter.dto;

import dev.matheuslf.desafio.inscritos.domain.model.Project;
import dev.matheuslf.desafio.inscritos.domain.model.enums.Priority;
import dev.matheuslf.desafio.inscritos.domain.model.enums.Status;

import java.time.LocalDate;

public class TaskResumoResponseDTO {

    private Long id;
    private String title;
    private Status statusEnum;
    private Project projectId;

    public TaskResumoResponseDTO() {
    }

    public TaskResumoResponseDTO(Long id, String title, Status statusEnum, Project projectId) {
        this.id = id;
        this.title = title;
        this.statusEnum = statusEnum;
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

    public Status getStatusEnum() {
        return statusEnum;
    }

    public void setStatusEnum(Status statusEnum) {
        this.statusEnum = statusEnum;
    }

    public Project getProjectId() {
        return projectId;
    }

    public void setProjectId(Project projectId) {
        this.projectId = projectId;
    }
}
