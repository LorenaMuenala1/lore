package com.programacion.avanzada.repository.impl;

import com.programacion.avanzada.db.Project;
import com.programacion.avanzada.db.User;
import com.programacion.avanzada.repository.inter.ProjectRepository;
import com.programacion.avanzada.repository.inter.UserRepository;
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
public class UserRepositoryImpl implements UserRepository {
    private final EntityManagerFactory em;
    private final ExecutorService executor;

    @Inject
    public UserRepositoryImpl(EntityManagerFactory em, ExecutorService executor){
        this.em = em;
        this.executor = executor;
    }


    @Override
    public Future<Optional<User>> findById(Integer id) {
        CompletableFuture<Optional<User>> future = new CompletableFuture<>();
        executor.submit(()->{
            var obj = em.callInTransaction(em ->em.find(User.class,id));
            future.complete(Optional.ofNullable(obj));
        });
        return future;
    }

    @Override
    public Future<List<User>> findAll() {
        CompletableFuture<List<User>> future = new CompletableFuture<>();
        executor.submit(()->{
            var obj = em.callInTransaction(
                    em->em.createQuery("select c from user c", User.class)
                            .getResultList());
            future.complete(obj);
        });
        return future;
    }

    @Override
    public void save(User user, Runnable onOk, Consumer<Exception> onError) {
            executor.submit(() -> {
                try {
                    em.runInTransaction(em -> {
                        em.persist(user);
                        onOk.run();
                    });
                } catch (Exception ex) {
                    onError.accept(ex);
                }
            });
        }


        @Override
    public void delete(Integer ID, Runnable onOk, Consumer<Exception> onError) {
        executor.submit(()->{
            try{
                em.runInTransaction(em->{
                    var obj = em.getReference(User.class);
                    em.remove(obj);
                    onOk.run();
                });

            }catch(Exception e){
                onError.accept(e);
            }
        });

    }

    @Override
    public void update(Integer id, User user, Runnable onOk, Consumer<Exception> onError) {
        executor.submit(()->{
            try{
                em.runInTransaction(
                        em->{
                            em.merge(user);
                            onOk.run();
                        }
                );
            }catch(Exception e){
                onError.accept(e);
            }
        });

    }
}
