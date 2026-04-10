package com.programacion.avanzada.servicios.impl;

import com.programacion.avanzada.db.Project;
import com.programacion.avanzada.db.Task;
import com.programacion.avanzada.db.User;
import com.programacion.avanzada.servicios.interç.ExportarService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;

@ApplicationScoped
public class ExportarDatosImpl implements ExportarService {
    @Inject
    ExecutorService executor;
    @Inject
    EntityManagerFactory emf;

    @Override
    public void exportar() throws Exception {
        Future<?> fProjects = executor.submit(crearTareaExportarProject("C:/dowload/proyectos.csv"));
        Future<?> fUser = executor.submit(crearTareaExportarUsuario("C:/dowload/user.csv"));
        Future<?> fTask = executor.submit(crearTareaExportarTask("C:/dowload/task.csv"));

        fProjects.get();
        fUser.get();
        fTask.get();

    }

    private Runnable crearTareaExportarUsuario(String filePath){
        return ()->{
            EntityManager em = emf.createEntityManager();
            Path path = Path.of(filePath);
            try{
                if(Files.exists(path.getParent())){
                    Files.createDirectories(path.getParent());
                }

                    Files.writeString(path, "name,password,created\n");

                em.createQuery("select u from User u", User.class)
                        .getResultStream()
                        .forEach(u->{
                            try{
                                String line = String.format("%s,%s,%s\n",
                                       u.getName(),
                                u.getPasword(),
                                u.getCreated());
                                Files.writeString(Path.of(filePath),line, StandardOpenOption.APPEND);
                            }catch(IOException e){
                                e.printStackTrace();
                            }
                        });

            } catch (IOException e) {
                throw new RuntimeException(e);
            } finally {
                em.close();
            }
        };
    }


    private Runnable crearTareaExportarProject(String filePath){
        return ()->{
            EntityManager em = emf.createEntityManager();
            Path path = Path.of(filePath);
            AtomicInteger count = new AtomicInteger();
            try{
                    Files.writeString(path, "name,version,created\n");

                em.createQuery("select p from Project p", Project.class)
                        .getResultStream()
                        .forEach(p->{
                            try{
                                String line = String.format("%s,%s,%s\n",
                                        p.getName(),
                                        p.getVersion(),
                                        p.getCreated());
                                Files.writeString(Path.of(filePath),line, StandardOpenOption.APPEND);
                                count.incrementAndGet();
                                System.out.println("total de registros : "+ count.get());
                            }catch(IOException e){
                                e.printStackTrace();
                            }
                        });

            } catch (IOException e) {
                throw new RuntimeException(e);
            } finally {
                em.close();
            }
        };
    }

    private Runnable crearTareaExportarTask(String filePath){
    return ()->{
        EntityManager em = emf.createEntityManager();
        try{
                Files.writeString(Path.of(filePath),"userId,projectId,title,created\n");

            em.createQuery("select t from Task t", Task.class)
                    .getResultStream()
                    .forEach(t->{
                        try {
                            String line = String.format("%s,%s,%s,%s\n");
                            t.getUser().getId();
                            t.getProject().getId();
                            t.getTitle();
                            t.getCreated();
                            Files.writeString(Path.of(filePath), line, StandardOpenOption.APPEND);
                        }catch (Exception e){
                            e.printStackTrace();
                        }
                    });
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    };
}
}