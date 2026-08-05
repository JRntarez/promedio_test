package com.mycompany.Ejercicio2Integrador2.controller;

import com.mycompany.Ejercicio2Integrador2.model.Jugador;
import java.util.ArrayList;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class JugadorController {
    
    @PostMapping("/promedio")
    public String promedioAltura(@RequestBody List<Jugador> listaJugadores){
        List<Jugador> listaJuga = new ArrayList<Jugador>();
        listaJuga = listaJugadores;
        double suma = 0.0;
        double prom = 0.0;
        
        for(Jugador jugador:listaJuga){
            suma = suma + jugador.getEstatura();
        }
        
        prom = suma/(listaJuga.size());
        
        return "El promedio de altura es de: " + prom;
    }
    
    @GetMapping("/hola")
    public String decirHola(){
        return "hola mundo";
    }
}
