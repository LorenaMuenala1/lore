package com.programacion.avanzada.config;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Disposes;
import jakarta.enterprise.inject.Produces;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

@ApplicationScoped
public class JpaConfig {
    private EntityManagerFactory emf;

    @PostConstruct
    void init(){
        System.out.println("Ininicalizando Entity Manager Factory ");
        emf = Persistence.createEntityManagerFactory("avanzada");
    }
    @Produces
    public EntityManagerFactory entityManager(){
        System.out.println("Creando Entity Manager");
        return emf;
    }

    @PreDestroy
    void destroy(){
        System.out.println("Destruyendo Entity Manager Factory");
        if(emf!= null && emf.isOpen()){
            emf.close();
        }
    }
}
