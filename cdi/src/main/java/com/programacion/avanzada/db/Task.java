package com.programacion.avanzada.db;

import jakarta.annotation.Priority;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@ToString
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name ="tasks")
public class Task {

    public enum Priority{
        LOW,
        MEDIUN,
        HIGH
    }
    @Id
    @GeneratedValue(strategy = GenerationType.TABLE, generator = "gen_tasks")
    @TableGenerator(name = "gen_tasks",
    table = "claves_primarias",
    pkColumnName = "tabla",
    valueColumnName = "sigid",
    allocationSize = 1,
    pkColumnValue = "tasks")
    private Integer id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "project_id" )
    private Project project;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "user_id" )
    private User user;

    @Column(length = 64)
    private String title;

    @Column(length = 128)
    private String description;

    @Enumerated(EnumType.ORDINAL)
    private Priority priority;

    private LocalDateTime created;

    private LocalDateTime complete;

    private Integer version;

    public static Task of(String [] it, EntityManager em){
        Integer userId = Integer.valueOf(it[0]);
        Integer projectId = Integer.valueOf(it[1]);
String title = it[2];

return  Task.builder()
        .user(em.getReference(User.class, userId))
        .project(em.getReference(Project.class, projectId))
        .title(title)
        .created(LocalDateTime.now())
        .build();
    }

}
