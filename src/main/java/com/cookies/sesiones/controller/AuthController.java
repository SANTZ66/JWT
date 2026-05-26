package com.cookies.sesiones.controller;

import com.cookies.sesiones.service.JwtService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthController {

    private final JwtService jwtService;

    public AuthController(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @GetMapping("/login")
    public String login(
            @RequestParam String usuario,
            HttpServletResponse response) {

        String token = jwtService.generarToken(usuario);

        Cookie cookie = new Cookie("jwt", token);
        cookie.setHttpOnly(true);
        cookie.setPath("/");
        cookie.setMaxAge(60 * 60);

        response.addCookie(cookie);

        return "JWT generado para: " + usuario;
    }

    @GetMapping("/perfil")
    public String perfil(HttpServletRequest request) {

        Cookie[] cookies = request.getCookies();

        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if (cookie.getName().equals("jwt")) {
                    String token = cookie.getValue();
                    if (jwtService.esValido(token)) {
                        String usuario = jwtService.obtenerUsuario(token);
                        return "Bienvenido " + usuario;
                    }
                }
            }
        }

        return "Token invalido o inexistente";
    }

    @GetMapping("/logout")
    public String logout(HttpServletResponse response) {

        Cookie cookie = new Cookie("jwt", null);
        cookie.setMaxAge(0);
        cookie.setPath("/");
        response.addCookie(cookie);

        return "Sesion cerrada";
    }
}