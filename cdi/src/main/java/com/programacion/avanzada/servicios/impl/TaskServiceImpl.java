package com.programacion.avanzada.servicios.impl;

import com.programacion.avanzada.db.Task;
import com.programacion.avanzada.repository.inter.TaskRepository;
import com.programacion.avanzada.repository.inter.UserRepository;
import com.programacion.avanzada.servicios.interç.TaskService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
@ApplicationScoped
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;
    private final ExecutorService executor;

    @Inject
    public TaskServiceImpl(TaskRepository taskRepository,ExecutorService executor){
        this.taskRepository=  taskRepository;
        this.executor = executor;
    }

    @Override
    public Future<Optional<Task>> findById(Integer id) {

        return taskRepository.findById(id);
    }

    @Override
    public Future<List<Task>> findAll() {
        return null;
    }
}
