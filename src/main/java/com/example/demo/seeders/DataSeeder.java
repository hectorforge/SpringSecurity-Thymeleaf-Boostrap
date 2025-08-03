package com.example.demo.seeders;

import com.example.demo.models.Rol;
import com.example.demo.models.Usuario;
import com.example.demo.repositories.RolRepository;
import com.example.demo.repositories.UsuarioRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class DataSeeder {

    private final RolRepository rolRepository;
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    @PostConstruct
    public void init() {
        if (rolRepository.count() == 0) {
            Rol adminRole = rolRepository.save(new Rol(0, "ADMIN"));
            Rol userRole = rolRepository.save(new Rol(0, "USER"));
            Rol workerRole = rolRepository.save(new Rol(0, "WORKER"));

            usuarioRepository.save(Usuario.builder()
                    .nombre("Hector Julio")
                    .apellido("Hernandez")
                    .telefono("919658335")
                    .email("hector@gmail.com")
                    .password(passwordEncoder.encode("admin123"))
                    .roles(Set.of(adminRole))
                    .build());

            usuarioRepository.save(Usuario.builder()
                    .nombre("Carlos")
                    .apellido("Huamani")
                    .telefono("911234854")
                    .email("carlos@gmail.com")
                    .password(passwordEncoder.encode("carlos43"))
                    .roles(Set.of(userRole))
                    .build());

            usuarioRepository.save(Usuario.builder()
                    .nombre("Ana")
                    .apellido("Fernandez")
                    .telefono("977863849")
                    .email("ana@gmail.com")
                    .password(passwordEncoder.encode("34ana"))
                    .roles(Set.of(userRole))
                    .build());

            usuarioRepository.save(Usuario.builder()
                    .nombre("Luis")
                    .apellido("Franco")
                    .telefono("999778374")
                    .email("luis@gmail.com")
                    .password(passwordEncoder.encode("luis321"))
                    .roles(Set.of(userRole, workerRole))
                    .build());

            usuarioRepository.save(Usuario.builder()
                    .nombre("Elena")
                    .apellido("Bler")
                    .telefono("987678342")
                    .email("elena@gmail.com")
                    .password(passwordEncoder.encode("elena123"))
                    .roles(Set.of(userRole, workerRole))
                    .build());

            System.out.println("✅ USUARIOS Y ROLES CREADOS CON EXITO");
        }
    }
}