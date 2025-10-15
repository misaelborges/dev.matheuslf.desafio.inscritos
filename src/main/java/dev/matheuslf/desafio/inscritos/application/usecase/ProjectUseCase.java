package dev.matheuslf.desafio.inscritos.application.usecase;

import dev.matheuslf.desafio.inscritos.domain.model.Project;

import java.util.List;

public interface ProjectUseCase {

    Project save(Project project);
    List<Project> listProjects();
}
