package com.trayce.planeta;

import java.util.ArrayList;
import java.util.List;

public class AgenciaEspacial {
    private final String nombre;
    private final List<Planeta> planetas;  // Agregación

    public AgenciaEspacial(String nombre) {
        this.nombre = nombre;
        this.planetas = new ArrayList<>();
    }

    public void agregarPlaneta(Planeta p) {
        planetas.add(p);
    }

    public void mostrarPlanetas() {
        System.out.println("Agencia " + nombre + " estudia los siguientes planetas:");
        for (Planeta p : planetas) {
            System.out.println(" - " + p.getNombre());
        }
    }
}
