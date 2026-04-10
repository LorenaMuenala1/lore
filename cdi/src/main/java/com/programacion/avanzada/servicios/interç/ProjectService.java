package com.programacion.avanzada.servicios.interç;

import com.programacion.avanzada.db.Project;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.Future;

public interface ProjectService {
    Future<Optional<Project>> findById(Integer id);
    Future<List<Project>> findAll();
}
