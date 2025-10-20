package dev.matheuslf.desafio.inscritos.interfaceadapter.mapper;

import dev.matheuslf.desafio.inscritos.domain.model.Project;
import dev.matheuslf.desafio.inscritos.domain.model.Task;
import dev.matheuslf.desafio.inscritos.interfaceadapter.dto.TaskRequestDTO;
import dev.matheuslf.desafio.inscritos.interfaceadapter.dto.TaskResponseDTO;
import dev.matheuslf.desafio.inscritos.interfaceadapter.dto.TaskResumoResponseDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface TaskMapper {

    @Mapping(source = "projectId", target = "projectId")
    Task toEntity(TaskRequestDTO taskRequest);
    TaskResponseDTO toResponse(Task task);
    List<TaskResumoResponseDTO> toListResumoResponse(List<Task> tasks);

    default Project map(Long projectId) {
        if (projectId == null) {
            return null;
        }
        Project project = new Project();
        project.setId(projectId);
        return project;
    }
}
