package com.trayce.planeta;

public class Main {
    public static void main(String[] args) {
        // Planeta → Continente
        Planeta tierra = new Planeta("Tierra");
        Planeta marte = new Planeta("Marte");

        // Dependencia
        Profesor profe = new Profesor();
        profe.Geografia(tierra);

        System.out.println();

        // Agencia Espacial estudia planetas
        AgenciaEspacial nasa = new AgenciaEspacial("NASA");
        nasa.agregarPlaneta(tierra);
        nasa.agregarPlaneta(marte);
        nasa.mostrarPlanetas();
    }
}
