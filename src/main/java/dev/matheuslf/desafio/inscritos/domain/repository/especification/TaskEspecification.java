package dev.matheuslf.desafio.inscritos.domain.repository.especification;

import dev.matheuslf.desafio.inscritos.domain.model.Task;
import dev.matheuslf.desafio.inscritos.domain.model.enums.Priority;
import dev.matheuslf.desafio.inscritos.domain.model.enums.Status;
import org.springframework.data.jpa.domain.Specification;

public class TaskEspecification {

    public static Specification<Task> withStatus(String status) {
        return (root, query, cb) ->
                status == null ? null : cb.equal(root.get("statusEnum"), Status.valueOf(status.toUpperCase()));
    }

    public static Specification<Task> withPriority(String priority) {
        return (root, query, cb) ->
                priority == null ? null : cb.equal(root.get("priorityEnum"), Priority.valueOf(priority.toUpperCase()));
    }

    public static Specification<Task> withId(Long projectId) {
        return (root, query, cb) ->
                projectId == null ? null : cb.equal(root.get("projectId").get("id"), projectId);
    }

    public static Specification<Task> isActive() {
        return (root, query, cb) -> cb.equal(root.get("active"), true);
    }
}
