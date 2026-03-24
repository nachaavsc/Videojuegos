package com.videojuegos.microservicio.repository;
import org.springframework.stereotype.Repository;


import java.util.ArrayList;
import java.util.List;

@Repository
public class VideosjuegosRepository {
    private List<String> juegos = new ArrayList<>();

    public VideosjuegosRepository(){
        juegos.add("Fifa");
        juegos.add("Minecraf");
        juegos.add("Mario kart");
        juegos.add("Mortal combar");
    }

    public List<String> obtenerjuegos(){
        return juegos;
    }
    //metodo agregado (post)
    public void agregarJuego(String nombre){
        juegos.add(nombre);
    }
}

