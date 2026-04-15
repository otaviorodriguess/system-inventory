package com.inventario.systeminventory.controllers;

import com.inventario.systeminventory.entities.Url;
import com.inventario.systeminventory.repositories.UrlRepository;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

@RestController
@RequestMapping("/u") // Usaremos /u para ficar curto
public class UrlController {

    @Autowired
    private UrlRepository repository;

    // 1. Criar o encurtador
    @PostMapping("/shorten")
    public Url shorten(@RequestBody Url url) {
        // Lógica simples: usamos os primeiros 5 caracteres do UUID como código
        String code = java.util.UUID.randomUUID().toString().substring(0, 5);
        url.setShortCode(code);
        return repository.save(url);
    }

    // 2. Redirecionar
    @GetMapping("/{code}")
    public void redirect(@PathVariable String code, HttpServletResponse response) throws IOException {
        Url url = repository.findByShortCode(code); // Precisamos criar esse método no Repository!
        if (url != null) {
            response.sendRedirect(url.getOriginalUrl());
        }
    }
}