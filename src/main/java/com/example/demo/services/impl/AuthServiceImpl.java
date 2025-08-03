package com.example.demo.services.impl;

import com.example.demo.dto.UsuarioLoginDto;
import com.example.demo.dto.UsuarioRegisterDto;
import com.example.demo.models.Rol;
import com.example.demo.models.Usuario;
import com.example.demo.repositories.RolRepository;
import com.example.demo.repositories.UsuarioRepository;
import com.example.demo.services.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    private final UsuarioRepository usuarioRepository;
    private final RolRepository rolRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public Usuario register(UsuarioRegisterDto dto) {
        if (usuarioRepository.findByEmail(dto.getEmail()).isPresent()) {
            throw new RuntimeException("Ya existe un usuario con ese email");
        }

        if (!dto.getPassword().equals(dto.getConfirmarPassword())) {
            throw new RuntimeException("Las contraseñas no coinciden");
        }

        var rolUser = rolRepository.findByNombre("USER")
                .orElseGet(() -> {
                    var nuevoRol = new Rol();
                    nuevoRol.setNombre("USER");
                    return rolRepository.save(nuevoRol);
                });

        Usuario nuevoUsuario = Usuario.builder()
                .nombre(dto.getNombre())
                .apellido(dto.getApellido())
                .email(dto.getEmail())
                .telefono(dto.getTelefono())
                .password(passwordEncoder.encode(dto.getPassword()))
                .roles(Set.of(rolUser))
                .build();

        return usuarioRepository.save(nuevoUsuario);
    }

    @Override
    public Usuario login(UsuarioLoginDto dto) {
        // 1. Buscar el usuario por email
        Usuario usuario = usuarioRepository.findByEmail(dto.getEmail())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        // 2. Verificar la contraseña
        if (!passwordEncoder.matches(dto.getPassword(), usuario.getPassword())) {
            throw new RuntimeException("Contraseña incorrecta");
        }

        // 3. Retornar el usuario autenticado
        return usuario;
    }
}