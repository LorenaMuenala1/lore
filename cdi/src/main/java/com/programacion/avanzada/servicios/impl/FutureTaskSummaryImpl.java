package com.programacion.avanzada.servicios.impl;

import com.programacion.avanzada.servicios.dto.LastTask;
import com.programacion.avanzada.servicios.dto.TareasPrioridad;
import com.programacion.avanzada.servicios.dto.TaskSummary;
import com.programacion.avanzada.servicios.dto.UsuarioTareasCompletadas;
import com.programacion.avanzada.servicios.interç.FutureTaskSumamryService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManagerFactory;

import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
@ApplicationScoped
public class FutureTaskSummaryImpl implements FutureTaskSumamryService {

    private EntityManagerFactory emf;
    private ExecutorService executor;

    @Inject
    public FutureTaskSummaryImpl(EntityManagerFactory emf, ExecutorService executor){
        this.emf = emf;
        this.executor = executor;
    }

    @Override
    public Future<List<UsuarioTareasCompletadas>> tareasCompletadas() {
        CompletableFuture<List<UsuarioTareasCompletadas>> future = new CompletableFuture<>();
        String sql = """
                select 
                    o.user.name,
                    count(o) 
                from Task o
                where
                    o.complete is not null
                group by o.user.name
                having count(o)>5
                order by count(o) desc               
                """;

        executor.submit(()->{
            var obj = emf.callInTransaction(em->em.createQuery(
                    sql,UsuarioTareasCompletadas.class)
                    .getResultList());
            future.complete(obj);
        });
        return future;
    }

    @Override
    public Future<List<TaskSummary>> taskSummary(LocalDateTime fechaLimite) {
        CompletableFuture<List<TaskSummary>> future = new CompletableFuture<>();
        String sql="select t.title, t.project.name, t.user.name" +
                "from Task t" +
                "where t.created >: fechaLimite" +
                "group by t.title, t.project.name, t.user.name" +
                "order by t.title";

        executor.submit(()->{
            var obj = emf.callInTransaction(em->em.createQuery(
                    sql,TaskSummary.class)
                    .getResultList());
            future.complete(obj);
        });
        return future;
    }

    @Override
    public Future<List<UsuarioTareasCompletadas>> tareasHigh() {
        CompletableFuture<List<UsuarioTareasCompletadas>> future = new CompletableFuture<>();
        String sql ="select t.user.name, count(t)" +
                "from Task t" +
                "where t.priority = : priority" +
                "group by t.user.name" +
                "having count(t)>=1" +
                "order by count(t) desc";
        executor.submit(()->{
            var obj = emf.callInTransaction(em->em.createQuery(sql,UsuarioTareasCompletadas.class)
                    .getResultList());
            future.complete(obj);
        });
        return future;
    }

    @Override
    public Future<List<LastTask>> ultimaTarea() {
        CompletableFuture<List<LastTask>> future = new CompletableFuture<>();
        String sql = "select t.user.name, max(t.created)" +
                "from Task t" +
                "group by t.user.name, t.title" +
                "order by t.user.name";
        executor.submit(()->{
            var obj = emf.callInTransaction(em->em.createQuery(sql,LastTask.class)
                    .getResultList());
            future.complete(obj);
        });
        return future;
    }

    @Override
    public Future<List<TareasPrioridad>> totalTareas() {
        CompletableFuture<List<TareasPrioridad>> future = new CompletableFuture<>();

        String sql = "select t.priority, count(t)" +
                "from Task t" +
                "group by t.priority" +
                "order by count (t) desc";
        executor.submit(()->{
            var obj = emf.callInTransaction(em->em.createQuery(
                    sql,TareasPrioridad.class).getResultList());
            future.complete(obj);
        });
        return future;
    }
}
