package com.rivera.daw_12.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    // Página de inicio
    @GetMapping({"/", "/home"})
    public String home() {
        return "home";
    }

    // Página de login personalizada
    @GetMapping("/login")
    public String login() {
        return "login";
    }

    // Página de acceso denegado
    @GetMapping("/access-denied")
    public String accessDenied() {
        return "access-denied";
    }
}