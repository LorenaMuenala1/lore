package com.programacion.avanzada;

import com.programacion.avanzada.db.User;
import com.programacion.avanzada.repository.impl.UserRepositoryImpl;
import jakarta.enterprise.inject.se.SeContainer;
import jakarta.enterprise.inject.se.SeContainerInitializer;

public class Main {

        public static void main(String[] args) throws Exception {

            try (SeContainer container =
                         SeContainerInitializer.newInstance().initialize()) {

                UserRepositoryImpl userRepo =
                        container.select(UserRepositoryImpl.class).get();

                User u = new User();
                u.setName("lore");
                u.setPasword("123");
                u.setVersion(1);

                userRepo.save(
                        u,
                        () -> System.out.println("✅ Usuario guardado"),
                        e -> System.err.println("❌ Error: " + e.getMessage())
                );
                userRepo.findAll();

                System.out.println("⏳ Guardado enviado al executor...");

                // ⬅️ CLAVE
                Thread.sleep(3000);
            }
        }
    }

