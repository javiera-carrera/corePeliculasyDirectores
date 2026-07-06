package com.javiera.controladores;

import java.util.HashMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController // avisa a spring que esta clase manejararutas URL de tipo API
public class ControladorPeliculas {

    private static HashMap<String, String> listaPeliculas = new HashMap<String, String>();

    // llena el hashmap con datos de prueba
    public ControladorPeliculas() {
        listaPeliculas.put("Winnie the Pooh", "Don Hall");    
        listaPeliculas.put("El zorro y el sabueso", "Ted Berman");
        listaPeliculas.put("Tarzán", "Kevin Lima");        
        listaPeliculas.put("Mulán", "Barry Cook");
        listaPeliculas.put("Oliver", "Kevin Lima");    
        listaPeliculas.put("Big Hero 6", "Don Hall");    
    }

    // peliculas
    @GetMapping("/peliculas")
    public String obtenerTodasLasPeliculas() {
        //se unen las llaves con una coma
        return "Películas disponibles: " + String.join(", ", listaPeliculas.keySet());
    }

    // peliculas/{nombre}
    @GetMapping("/peliculas/{nombre}")
    public String obtenerPeliculaPorNombre(@PathVariable("nombre") String nombre) {
        // se busca si la pelicula existe
        if (listaPeliculas.containsKey(nombre)) {
            String director = listaPeliculas.get(nombre);
            return "Película: " + nombre + " - Director: " + director;
        } else {
            return "La película no se encuentra en nuestra lista.";
        }
    }

    //  /peliculas/director/{nombre}
    @GetMapping("/peliculas/director/{nombre}")
    public String obtenerPeliculasPorDirector(@PathVariable("nombre") String nombreDirector) {
        String resultado = "";
        
        // se busca coincidencia de director y peliculas
        for (String pelicula : listaPeliculas.keySet()) {
            if (listaPeliculas.get(pelicula).equalsIgnoreCase(nombreDirector)) {
                if (!resultado.isEmpty()) {
                    resultado += ", ";
                }
                resultado += pelicula;
            }
        }
        
        // se devuelve coincidencias o mensaje
        if (!resultado.isEmpty()) {
            return "Películas de " + nombreDirector + ": " + resultado;
        } else {
            return "No contamos con películas con ese director en nuestra lista.";
        }
    }
}