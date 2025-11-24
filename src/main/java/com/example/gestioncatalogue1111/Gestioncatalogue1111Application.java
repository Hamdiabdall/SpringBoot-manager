package com.example.gestioncatalogue1111;

import com.example.gestioncatalogue1111.entities.AppRole;
import com.example.gestioncatalogue1111.entities.AppUser;
import com.example.gestioncatalogue1111.entities.Categorie;
import com.example.gestioncatalogue1111.entities.Produit;
import com.example.gestioncatalogue1111.repository.AppRoleRepository;
import com.example.gestioncatalogue1111.repository.AppUserRepository;
import com.example.gestioncatalogue1111.repository.CategorieRepository;
import com.example.gestioncatalogue1111.repository.ProduitRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;
import java.util.UUID;

@SpringBootApplication
public class Gestioncatalogue1111Application {

    @Bean
    CommandLineRunner runner(AppRoleRepository roleRepository, AppUserRepository appUserRepository,
            PasswordEncoder passwordEncoder) {
        return args -> {

            if (roleRepository.count() == 0) {
                roleRepository.save(AppRole.builder().nom("USER").build());
                roleRepository.save(AppRole.builder().nom("ADMIN").build());
            }

            AppRole roleUser = roleRepository.findById("USER").orElseThrow();
            AppRole roleAdmin = roleRepository.findById("ADMIN").orElseThrow();

            if (appUserRepository.count() == 0) {
                appUserRepository.save(AppUser.builder()
                        .id(UUID.randomUUID().toString())
                        .username("user")
                        .email("user@gmail.com")
                        .password(passwordEncoder.encode("1234"))
                        .roles(List.of(roleUser))
                        .build());

                appUserRepository.save(AppUser.builder()
                        .id(UUID.randomUUID().toString())
                        .username("admin")
                        .email("admin@gmail.com")
                        .password(passwordEncoder.encode("1234"))
                        .roles(List.of(roleUser, roleAdmin))
                        .build());
            }
        };
    }

    public static void main(String[] args) {
        SpringApplication.run(Gestioncatalogue1111Application.class, args);
    }

}
