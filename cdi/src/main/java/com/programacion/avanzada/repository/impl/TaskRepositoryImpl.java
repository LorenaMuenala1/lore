package com.programacion.avanzada.repository.impl;

import com.programacion.avanzada.db.Task;
import com.programacion.avanzada.repository.inter.TaskRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManagerFactory;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.function.Consumer;

@ApplicationScoped
public class TaskRepositoryImpl implements TaskRepository {
    private final EntityManagerFactory em;
    private final ExecutorService executor;

    @Inject
    public TaskRepositoryImpl(EntityManagerFactory em, ExecutorService executor){
        this.em = em;
        this.executor = executor;
    }

    @Override
    public Future<Optional<Task>> findById(Integer id) {
        CompletableFuture<Optional<Task>> future = new CompletableFuture<>();
        executor.submit(()->{
            var obj = em.callInTransaction(em->em.find(Task.class, id));
            future.complete(Optional.ofNullable(obj));
        });
        return future;
    }

    @Override
    public Future<List<Task>> findAll() {
        CompletableFuture<List<Task>> future = new CompletableFuture<>();
        executor.submit(()-> {
            var obj = em.callInTransaction(
                    em -> em.createQuery("Select c from Task c "
                                    , Task.class)
                            .getResultList());
            future.complete(obj);
        });
        return future;
    }

    @Override
    public void save(Task task, Runnable onOk, Consumer<Exception> onError) {
        executor.submit(()->{
            try{
                em.runInTransaction(em->{
                    em.persist(task);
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
                    var obj = em.getReference(Task.class,id);
                    em.remove(obj);
                    onOk.run();
                });

            } catch (Exception e) {
                onError.accept(e);
            }
        });

    }

    @Override
    public void update(Integer id, Task task, Runnable onOk, Consumer<Exception> onError) {

        executor.submit(()->{
            try{
                em.runInTransaction(em->{
                    em.merge(task);
                    onOk.run();
                });
            }catch (Exception e){
                onError.accept(e);
            }
        });
    }
}
