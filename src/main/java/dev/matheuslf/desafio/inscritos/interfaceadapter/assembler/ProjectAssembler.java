package dev.matheuslf.desafio.inscritos.interfaceadapter.assembler;

import dev.matheuslf.desafio.inscritos.domain.model.Project;
import dev.matheuslf.desafio.inscritos.interfaceadapter.controller.ProjectController;
import dev.matheuslf.desafio.inscritos.interfaceadapter.dto.ProjectResponseDTO;
import dev.matheuslf.desafio.inscritos.interfaceadapter.dto.ProjectResumoResponseDTO;
import dev.matheuslf.desafio.inscritos.interfaceadapter.mapper.ProjectMapper;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.stereotype.Component;

import java.util.List;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;

@Component
public class ProjectAssembler {

    private final ProjectMapper projectMapper;

    public ProjectAssembler(ProjectMapper projectMapper) {
        this.projectMapper = projectMapper;
    }

    public EntityModel<ProjectResponseDTO> toResponse(Project project) {
        ProjectResponseDTO medicoResponseDTO = projectMapper.toResponse(project);

        return EntityModel.of(medicoResponseDTO)
                .add(linkTo(ProjectController.class).withRel("medicos"));
    }

    public CollectionModel<EntityModel<ProjectResumoResponseDTO>> toListResumoResponse(List<Project> projects) {
        List<ProjectResumoResponseDTO> dtos = projectMapper.toListResumoResponse(projects);

        List<EntityModel<ProjectResumoResponseDTO>> resumoResponseDTOS =
                dtos.stream()
                        .map(EntityModel::of).toList();

        return CollectionModel.of(resumoResponseDTOS)
                .add(linkTo(ProjectController.class).withRel("medicos"));
    }
}
