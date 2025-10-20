package dev.matheuslf.desafio.inscritos.domain.model;

import dev.matheuslf.desafio.inscritos.domain.model.enums.Priority;
import dev.matheuslf.desafio.inscritos.domain.model.enums.Status;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.Objects;

@Entity(name = "tasks")
@Table(name = "tasks")
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private Status statusEnum;

    @Enumerated(EnumType.STRING)
    @Column(name = "priority")
    private Priority priorityEnum;
    private LocalDate dueDate;

    @ManyToOne
    @JoinColumn(name = "project_id")
    private Project projectId;

    private Boolean active;

    public Task() {
    }

    public Task(Long id, String title, String description, Status statusEnum, Priority priorityEnum, LocalDate dueDate,
                Project projectId, Boolean active) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.statusEnum = statusEnum;
        this.priorityEnum = priorityEnum;
        this.dueDate = dueDate;
        this.projectId = projectId;
        this.active = active;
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

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Task task = (Task) o;
        return Objects.equals(id, task.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
