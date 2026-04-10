package com.programacion.avanzada.db;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@ToString (exclude = {"task"})
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name ="projects")
public class Project {
    @Id
    @GeneratedValue(strategy = GenerationType.TABLE, generator = "gen_projects")
    @TableGenerator(name = "gen_projects",
    table ="claves_primarias",
    pkColumnName = "tabla",
    valueColumnName = "sigid",
    allocationSize = 1,
    pkColumnValue = "projects")
    private Integer id;

    @Column(length = 64)
    private String name;

    private Integer version;

    private LocalDateTime created;

    @OneToMany(mappedBy= "project", fetch = FetchType.LAZY)
    private List<Task> task;

    public static Project of(String [] it){
        String nombre = it[0];
        Integer version = Integer.valueOf(it[1]);

        return  Project.builder()
                .name(nombre)
                .version(version)
                .created(LocalDateTime.now())
                .build();
    }

}
