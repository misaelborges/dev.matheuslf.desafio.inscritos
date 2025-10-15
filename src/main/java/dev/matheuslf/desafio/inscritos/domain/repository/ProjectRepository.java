package dev.matheuslf.desafio.inscritos.domain.repository;

import dev.matheuslf.desafio.inscritos.domain.model.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProjectRepository extends JpaRepository<Project, Long> {
}
