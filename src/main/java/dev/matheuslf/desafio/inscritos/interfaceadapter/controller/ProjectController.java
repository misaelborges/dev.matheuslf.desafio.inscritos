package dev.matheuslf.desafio.inscritos.interfaceadapter.controller;

import dev.matheuslf.desafio.inscritos.application.service.ProjectService;
import dev.matheuslf.desafio.inscritos.domain.model.Project;
import dev.matheuslf.desafio.inscritos.interfaceadapter.assembler.ProjectAssembler;
import dev.matheuslf.desafio.inscritos.interfaceadapter.dto.ProjectRequestDTO;
import dev.matheuslf.desafio.inscritos.interfaceadapter.dto.ProjectResponseDTO;
import dev.matheuslf.desafio.inscritos.interfaceadapter.dto.ProjectResumoResponseDTO;
import dev.matheuslf.desafio.inscritos.interfaceadapter.mapper.ProjectMapper;
import jakarta.validation.Valid;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/projects")
public class ProjectController {

    private final ProjectService projectService;
    private final ProjectAssembler projectAssembler;
    private final ProjectMapper projectMapper;

    public ProjectController(ProjectService projectService, ProjectAssembler projectAssembler, ProjectMapper projectMapper) {
        this.projectService = projectService;
        this.projectAssembler = projectAssembler;
        this.projectMapper = projectMapper;
    }

    @PostMapping
    public ResponseEntity<EntityModel<ProjectResponseDTO>> saveProject(@RequestBody @Valid ProjectRequestDTO requestDTO) {
        Project project = projectService.save(projectMapper.toEntity(requestDTO));
        EntityModel<ProjectResponseDTO> responseDTO = projectAssembler.toResponse(project);
        return ResponseEntity.ok().body(responseDTO);
    }

    @GetMapping
    public ResponseEntity<CollectionModel<EntityModel<ProjectResumoResponseDTO>>> listProjects() {

        List<Project> projects = projectService.listProjects();
        CollectionModel<EntityModel<ProjectResumoResponseDTO>> listResumoResponseDTO = projectAssembler.toListResumoResponse(projects);
        return ResponseEntity.ok().body(listResumoResponseDTO);
    }
}
