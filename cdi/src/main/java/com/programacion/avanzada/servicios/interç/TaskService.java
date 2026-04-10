package com.programacion.avanzada.servicios.interç;

import com.programacion.avanzada.db.Project;
import com.programacion.avanzada.db.Task;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.Future;

public interface TaskService {
    Future<Optional<Task>> findById(Integer id);
    Future<List<Task>> findAll();
}
