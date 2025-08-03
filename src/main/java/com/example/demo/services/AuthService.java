package com.example.demo.services;

import com.example.demo.dto.UsuarioLoginDto;
import com.example.demo.dto.UsuarioRegisterDto;
import com.example.demo.models.Usuario;
import org.springframework.stereotype.Component;

@Component
public interface AuthService {
    Usuario register(UsuarioRegisterDto usuario);
    Usuario login(UsuarioLoginDto usuario);
}