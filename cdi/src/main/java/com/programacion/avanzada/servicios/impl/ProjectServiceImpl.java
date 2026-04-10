package com.programacion.avanzada.servicios.impl;

import com.programacion.avanzada.db.Project;
import com.programacion.avanzada.repository.inter.ProjectRepository;
import com.programacion.avanzada.repository.inter.TaskRepository;
import com.programacion.avanzada.servicios.interç.ProjectService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
@ApplicationScoped
public class ProjectServiceImpl implements ProjectService {
    private final ProjectRepository projectRepository;
    private final ExecutorService executor;

    @Inject
    public ProjectServiceImpl(ProjectRepository projectRepository,ExecutorService executor){
        this.projectRepository=  projectRepository;
        this.executor = executor;
    }

    @Override
    public Future<Optional<Project>> findById(Integer id) {
        return projectRepository.findById(id);
    }

    @Override
    public Future<List<Project>> findAll() {

        return projectRepository.findAll();
    }
}
