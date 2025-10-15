package dev.matheuslf.desafio.inscritos.interfaceadapter.mapper;

import dev.matheuslf.desafio.inscritos.domain.model.Project;
import dev.matheuslf.desafio.inscritos.interfaceadapter.dto.ProjectRequestDTO;
import dev.matheuslf.desafio.inscritos.interfaceadapter.dto.ProjectResponseDTO;
import dev.matheuslf.desafio.inscritos.interfaceadapter.dto.ProjectResumoResponseDTO;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProjectMapper {

    Project toEntity(ProjectRequestDTO projectRequest);
    ProjectResponseDTO toResponse(Project project);
    List<ProjectResumoResponseDTO> toListResumoResponse(List<Project> projects);
}
