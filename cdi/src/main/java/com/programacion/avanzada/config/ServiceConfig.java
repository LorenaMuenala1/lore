package com.programacion.avanzada.config;

import com.programacion.avanzada.servicios.impl.TaskSummaryServiceImpl;
import com.programacion.avanzada.servicios.interç.TaskSummaryService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Produces;
import jakarta.persistence.EntityManagerFactory;

import java.util.concurrent.ExecutorService;

@ApplicationScoped
public class ServiceConfig {

    @ApplicationScoped
    @Produces
    public TaskSummaryService taskSummaryService(EntityManagerFactory emf, ExecutorService executor){
        return new TaskSummaryServiceImpl(emf, executor);
    }
}
