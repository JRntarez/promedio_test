package com.mycompany.Ejercicio2Integrador2.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Jugador {
    private String id;
    private String dni;
    private String nombre;
    private String apellid;
    private int edad;
    private double peso;
    private double estatura;

    public Jugador() {
    }

    public Jugador(String id, String dni, String nombre, String apellid, int edad, double peso, double estatura) {
        this.id = id;
        this.dni = dni;
        this.nombre = nombre;
        this.apellid = apellid;
        this.edad = edad;
        this.peso = peso;
        this.estatura = estatura;
    }
    
    
}
