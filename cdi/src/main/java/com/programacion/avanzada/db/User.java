package com.programacion.avanzada.db;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@ToString (exclude = {"tasks"})
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name ="users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.TABLE, generator = "gen_users")
    @TableGenerator(name = "gen_users",
    table = "claves_primarias",
    pkColumnName = "tabla",
    valueColumnName = "sigid",
    allocationSize = 1,
    pkColumnValue = "users")
    private Integer id;

    @Column(length = 64)
    private String name;

    @Column(length = 64)
    private String pasword;

    private LocalDateTime created;
    private Integer version;

    @OneToMany(mappedBy = "user", fetch = FetchType.LAZY)
    private List<Task> tasks;

    public static User of(String []it){
        String nombre = it[0];
        String password = it[1];

        return User.builder()
                .name(nombre)
                .pasword(password)
                .version(1)
                .created( LocalDateTime.now())
                .build();
    }


}
