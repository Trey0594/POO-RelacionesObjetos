package com.trayce.planeta;

import java.util.ArrayList;
import java.util.List;

public class Planeta {private final String nombre;
    private final List<Continente> continentes;

    // Constructor
    public Planeta(String nombre) {
        this.nombre = nombre;
        this.continentes = new ArrayList<>();

        // Composición: el Planeta crea sus continentes
        continentes.add(new Continente("América", 42.55));
        continentes.add(new Continente("Europa", 10.18));
        continentes.add(new Continente("África", 30.37));
        continentes.add(new Continente("Asia", 44.58));
        continentes.add(new Continente("Oceanía", 8.53));
        continentes.add(new Continente("Antártida", 14.2));
    }

    public String getNombre() {
        return nombre;
    }

    public void listarContinentes() {
        System.out.println("Continentes de " + nombre + ":");
        for (Continente c : continentes) {
            System.out.println(" - " + c);
        }
    }
}
