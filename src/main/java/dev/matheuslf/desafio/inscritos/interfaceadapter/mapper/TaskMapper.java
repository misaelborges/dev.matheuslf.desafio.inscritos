package dev.matheuslf.desafio.inscritos.interfaceadapter.mapper;

import dev.matheuslf.desafio.inscritos.domain.model.Task;
import dev.matheuslf.desafio.inscritos.interfaceadapter.dto.TaskRequestDTO;
import dev.matheuslf.desafio.inscritos.interfaceadapter.dto.TaskResponseDTO;
import dev.matheuslf.desafio.inscritos.interfaceadapter.dto.TaskResumoResponseDTO;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface TaskMapper {

    Task toEntity(TaskRequestDTO taskRequest);
    TaskResponseDTO toResponse(Task task);
    List<TaskResumoResponseDTO> toListResumoResponse(List<Task> tasks);

}
