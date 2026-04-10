package com.programacion.avanzada.config;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Produces;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@ApplicationScoped
public class ExecutorConfig {
    private ExecutorService executor;

    @PostConstruct
   void init(){
        int hilos = Runtime.getRuntime().availableProcessors();
        executor = Executors.newFixedThreadPool(hilos);
    }

    @Produces
    public ExecutorService executorService(){
        return executor;
    }

    @PreDestroy
    void destroy(){
        executor.shutdown();
    }
}
