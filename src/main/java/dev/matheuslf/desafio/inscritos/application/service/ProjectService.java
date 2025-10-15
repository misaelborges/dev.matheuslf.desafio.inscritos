package dev.matheuslf.desafio.inscritos.application.service;

import dev.matheuslf.desafio.inscritos.application.usecase.ProjectUseCase;
import dev.matheuslf.desafio.inscritos.domain.model.Project;
import dev.matheuslf.desafio.inscritos.domain.repository.ProjectRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjectService implements ProjectUseCase {

    private final ProjectRepository projectRepository;

    public ProjectService(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    @Override
    public Project save(Project project) {
        return projectRepository.save(project);
    }

    @Override
    public List<Project> listProjects() {
        return projectRepository.findAll();
    }
}
