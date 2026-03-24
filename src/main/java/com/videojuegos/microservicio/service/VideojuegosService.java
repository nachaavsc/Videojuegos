package com.videojuegos.microservicio.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.videojuegos.microservicio.repository.VideosjuegosRepository;

@Service
public class VideojuegosService {

    private final VideosjuegosRepository repository;
    
    public VideojuegosService(VideosjuegosRepository repository){
        this.repository = repository;
    }
    public List<String> listar(){
        return repository.obtenerjuegos();
    }
    public void agregar(String nombre){
        repository.agregarJuego(nombre);
    }
}
