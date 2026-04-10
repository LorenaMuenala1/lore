package com.programacion.avanzada.servicios.impl;

import com.programacion.avanzada.db.Project;
import com.programacion.avanzada.db.Task;
import com.programacion.avanzada.db.User;
import com.programacion.avanzada.servicios.interç.ServicioImportar;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;

@ApplicationScoped
public class ServicioImportarImpl implements ServicioImportar {
    @Inject
    private ExecutorService executor;
    @Inject
    private EntityManagerFactory emf;

    public static final String FILE_TASKS = "src/main/resources/data/tareas.csv";
    public static final String FILE_USERS = "src/main/resources/data/usuarios.csv";

    @Override
    public void importar() throws Exception {
        Future<?> projects = executor.submit(crearTareaProject());
        Future<?> usuarios= executor.submit(crearTareaUser());
        Future<?> tasks = executor.submit(crearTareaTask());

        projects.get();
        usuarios.get();
        tasks.get();

        System.out.println("importacion completa");
    }

    private Runnable crearTareaProject(){
        return ()->{
            EntityManager em = emf.createEntityManager();
            AtomicInteger count = new AtomicInteger();

            try{
                em.getTransaction().begin();

                Files.lines(Path.of("src/main/resources/data/proyectos.csv"))
                        .skip(1)
                        .map(line -> line.split(","))
                        .forEach(data->{
                            Project p = Project.of(data);
                        });

                em.getTransaction().commit();
                System.out.println("Projects importados :" +count.get());
            } catch (Exception e) {
                em.getTransaction().rollback();
                e.printStackTrace();

            }finally{
                em.close();
            }
        };
    }

    private Runnable crearTareaUser (){
        return ()->{
            EntityManager em = emf.createEntityManager();
            AtomicInteger count = new AtomicInteger();

            try{
                em.getTransaction().begin();
                Files.lines(Path.of("src/main/resources/data/tareas.csv"))
                        .skip(1)
                        .map(line->line.split(","))
                        .forEach(data->{
                            User u = User.of(data);
                        });
                em.getTransaction().commit();
                System.out.println("usuarios importados"+ count.get());
            } catch (Exception e) {
                em.getTransaction().rollback();
                e.printStackTrace();

            }finally{
                em.close();
            }
        };
    }

    private Runnable crearTareaTask(){
        return  ()->{
            EntityManager em = emf.createEntityManager();
            AtomicInteger count = new AtomicInteger();
            try{
                Files.lines(Path.of("src/main/resources/data/usuarios.csv"))
                        .skip(1)
                        .map(lines->lines.split(","))
                        .forEach(data->{
                            Task t = Task.of(data, em);
                            em.persist(t);
                            System.out.println("usuarios importados"+ count.get());
                        });

            } catch (Exception e) {
                em.getTransaction().rollback();
                e.printStackTrace();

            }finally{
                em.close();
            }

        };
    }

}

