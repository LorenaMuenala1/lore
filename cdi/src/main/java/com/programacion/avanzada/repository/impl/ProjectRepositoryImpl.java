package com.programacion.avanzada.repository.impl;

import com.programacion.avanzada.db.Project;
import com.programacion.avanzada.repository.inter.ProjectRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.function.Consumer;

@ApplicationScoped
public class ProjectRepositoryImpl implements ProjectRepository {
    private final EntityManagerFactory em;
    private final ExecutorService executor;

    @Inject
    public ProjectRepositoryImpl(EntityManagerFactory em, ExecutorService executor){
        this.em = em;
        this.executor = executor;
    }

    @Override
    public Future<Optional<Project>> findById(Integer id) {
        CompletableFuture<Optional<Project>> future = new CompletableFuture<>();
        executor.submit(()->{
            var obj = em.callInTransaction(em->em.find(Project.class,id));
            future.complete(Optional.ofNullable(obj));
        });
        return future;

    }

    @Override
    public Future<List<Project>> findAll() {
        CompletableFuture<List<Project>> future = new CompletableFuture<>();
        executor.submit(()->{
            String sql="select p from Project p ";
            var obj = em.callInTransaction(
                    em->em.createQuery(sql,Project.class)
                            .getResultList());
            future.complete(obj);
        });
        return future;
    }

    @Override
    public void save(Project project, Runnable onOk, Consumer<Exception> onError) {
        executor.submit(()->{
    try{
         em.runInTransaction(em->{
            em.persist(project);
            onOk.run();
        });

    }catch(Exception e){
    onError.accept(e);
    }
        });
    }

    @Override
    public void update(Integer id, Project project, Runnable onOk, Consumer<Exception> onError) {
        executor.submit(()->{
            try {
                em.runInTransaction(em -> {
                    em.merge(project);
                    onOk.run();
                });
            }catch(Exception e){
                onError.accept(e);
            }
        });

    }
    @Override
    public void delete(Integer id, Runnable onOk, Consumer<Exception> onError) {
        executor.submit(()->{
            try{
                em.runInTransaction(em->{
                    var obj = em.getReference(Project.class,id);
                    em.remove(obj);
                    onOk.run();
                });

            }catch(Exception e){
                onError.accept(e);
            }
        });

    }
}
