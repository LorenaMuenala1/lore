package com.programacion.avanzada.servicios.impl;

import com.programacion.avanzada.db.Task;
import com.programacion.avanzada.servicios.dto.LastTask;
import com.programacion.avanzada.servicios.dto.TareasPrioridad;
import com.programacion.avanzada.servicios.dto.TaskSummary;
import com.programacion.avanzada.servicios.dto.UsuarioTareasCompletadas;
import com.programacion.avanzada.servicios.interç.TaskSummaryService;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManagerFactory;

import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.ExecutorService;

public class TaskSummaryServiceImpl implements TaskSummaryService {

    private final EntityManagerFactory emf;

    @Inject
    public TaskSummaryServiceImpl(EntityManagerFactory emf, ExecutorService executor){
        this.emf = emf;
    }

    @Override
    public List<UsuarioTareasCompletadas> tareasCompletadas() {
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
        return emf.callInTransaction(em ->
            em.createQuery(sql, UsuarioTareasCompletadas.class)
                    .getResultList());
    }

    @Override
    public List<TaskSummary> taskSummary(LocalDateTime fechaLimite) {
        String sql="select t.title, t.project.name, t.user.name" +
                "from Task t" +
                "where t.created >: fechaLimite" +
                "group by t.title, t.project.name, t.user.name" +
                "order by t.title";
        return emf.callInTransaction(em->em.createQuery(sql, TaskSummary.class)
                .setParameter("fechaLimite",fechaLimite)
                .getResultList());
    }

    @Override
    public List<UsuarioTareasCompletadas> tareasHigh( ) {
        String sql ="select t.user.name, count(t)" +
                "from Task t" +
                "where t.priority = : priority" +
                "group by t.user.name" +
                "having count(t)>=1" +
                "order by count(t) desc";
        return emf.callInTransaction(em->em.createQuery(sql,UsuarioTareasCompletadas.class)
                .setParameter("priority", Task.Priority.HIGH)
                .getResultList());
    }

    @Override
    public List<LastTask> ultimaTarea() {
        String sql = "select t.user.name, max(t.created)" +
                "from Task t" +
                "group by t.user.name, t.title" +
                "order by t.user.name";
        return emf.callInTransaction(em->em.createQuery(sql, LastTask.class).getResultList());
    }

    @Override
    public List<TareasPrioridad> totalTareas() {
        String sql = "select t.priority, count(t)" +
                "from Task t" +
                "group by t.priority" +
                "order by count (t) desc";
        return emf.callInTransaction(em->em.createQuery(sql,TareasPrioridad.class)
                .getResultList());
    }
}
