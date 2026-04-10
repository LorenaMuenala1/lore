package com.programacion.avanzada.servicios.impl;

import com.programacion.avanzada.db.User;
import com.programacion.avanzada.repository.inter.UserRepository;
import com.programacion.avanzada.servicios.interç.UserService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
@ApplicationScoped
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final ExecutorService executor;

    @Inject
    public UserServiceImpl(UserRepository userRepository,ExecutorService executor){
        this.userRepository=  userRepository;
        this.executor = executor;
    }
    @Override
    public Future<Optional<User>> findById(Integer id) {

        return userRepository.findById(id);
    }

    @Override
    public Future<List<User>> findAll() {

        return userRepository.findAll();
    }
}
