package com.programacion.avanzada.servicios.interç;

import com.programacion.avanzada.db.Project;
import com.programacion.avanzada.db.User;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.Future;

public interface UserService {
    Future<Optional<User>> findById(Integer id);
    Future<List<User>> findAll();
}
