package com.example.biblioteca.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/")
public class HomeController {

    @GetMapping
    public Map<String, String> home() {
        return Map.of(
                "mensagem", "Bem-vindo ao Sistema de Biblioteca",
                "apiLivros", "/api/livros",
                "h2Console", "/h2-console"
        );
    }
}
