package com.cookies.sesiones.controller;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SessionController {

    @GetMapping("/login")
    public String login(HttpServletResponse response) {

        Cookie cookie = new Cookie("usuario", "Cristian");

        // Duración de la cookie: 1 hora
        cookie.setMaxAge(3600);

        // Disponible en toda la aplicación
        cookie.setPath("/");

        // Agregar cookie al navegador
        response.addCookie(cookie);

        return "Sesion iniciada correctamente";
    }

    @GetMapping("/perfil")
    public String perfil(HttpServletRequest request) {

        Cookie[] cookies = request.getCookies();

        if (cookies != null) {

            for (Cookie cookie : cookies) {

                if (cookie.getName().equals("usuario")) {

                    return "Bienvenido " + cookie.getValue();
                }
            }
        }

        return "No hay sesion activa";
    }
}