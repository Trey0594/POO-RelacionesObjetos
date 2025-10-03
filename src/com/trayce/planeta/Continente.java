package com.trayce.planeta;

public class Continente {
    private final String nombre;
    private final double areaMillonesKm2;

    // Constructor
    public Continente(String nombre, double areaMillonesKm2) {
        this.nombre = nombre;
        this.areaMillonesKm2 = areaMillonesKm2;
    }

    // Getters
    public String getNombre() {
        return nombre;
    }

    public double getAreaMillonesKm2() {
        return areaMillonesKm2;
    }

    @Override
    public String toString() {
        return nombre + " (" + areaMillonesKm2 + " M km²)";
    }
}
