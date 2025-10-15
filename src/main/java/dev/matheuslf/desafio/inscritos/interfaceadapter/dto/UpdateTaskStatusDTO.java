package dev.matheuslf.desafio.inscritos.interfaceadapter.dto;

import dev.matheuslf.desafio.inscritos.domain.model.enums.Status;
import jakarta.validation.constraints.NotNull;

public class UpdateTaskStatusDTO {

    @NotNull(message = "Status é obrigatório")
    private Status status;

    public UpdateTaskStatusDTO() {
    }

    public UpdateTaskStatusDTO(Status status) {
        this.status = status;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }
}
