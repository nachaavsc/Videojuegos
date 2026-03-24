package com.videojuegos.microservicio.controller;

import com.videojuegos.microservicio.service.VideojuegosService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("juegos")
public class VideojuegosController {

    private final VideojuegosService service;

    public VideojuegosController(VideojuegosService service){
        this.service = service;
    }
    @GetMapping("Listar")
    public List<String> listar(){
        return service.listar();
    }
    @PostMapping("agregar")
    public String agregar(@RequestBody java.util.Map<String, String> body) {
    String nombre = body.get("nombre");
    service.agregar(nombre);
    return "Juego agregado";
}
    
}
