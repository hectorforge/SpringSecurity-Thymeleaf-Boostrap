package com.example.demo.controllers;

import com.example.demo.security.user.CustomUserDetails;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/home")
public class HomeController {

    /*
    * Hay dos formas de poder obtener los datos del usuario authenticado
    * Primera forma:
    * Usando el AuthenticationPrincipal el cual se guarda en el mismo tipo de la clase
    * implementadora del UserDetails
    *
    * Segurda forma:
    * Usando el SecurityContextHolder , se puede obtener el authentication para despues
    * ingresar a sus propiedades
     */

    @GetMapping()
    public String index(@AuthenticationPrincipal CustomUserDetails userDetails, Model model) {
        model.addAttribute("nombreCompleto",userDetails.getUsuarioCompleto());
        return "index";
    }

    @GetMapping("/details")
    public String detalles(Model model) {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();

        model.addAttribute("correo",userDetails.getUsername());
        model.addAttribute("contra",userDetails.getPassword());
        model.addAttribute("telefono",userDetails.getUsuario().getTelefono());
        return "details";
    }

}