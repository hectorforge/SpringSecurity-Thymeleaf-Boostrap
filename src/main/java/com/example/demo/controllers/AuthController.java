package com.example.demo.controllers;

import com.example.demo.dto.UsuarioLoginDto;
import com.example.demo.dto.UsuarioRegisterDto;
import com.example.demo.services.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    // Vista del login
    @GetMapping("/login")
    public String login(Model model) {
        model.addAttribute("usuario", new UsuarioLoginDto());
        return "auth/login";
    }

    // No hay post para el login ya que SpringSecurity lo maneja de manera interna.

    // Vista del register
    @GetMapping("/register")
    public String register(Model model){
        model.addAttribute("usuario", new UsuarioRegisterDto());
        return "auth/register";
    }

    @PostMapping("/register")
    public String registerSubmit(@Valid @ModelAttribute("usuario") UsuarioRegisterDto usuarioDto, BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "auth/register";
        }
        authService.register(usuarioDto);
        return "redirect:/login?success";
    }
}