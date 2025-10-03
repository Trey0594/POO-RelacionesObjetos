package com.trayce.planeta;

public class Profesor {
    public void Geografia(Planeta planeta) {  // dependencia
    System.out.println("Hoy vamos a estudiar el planeta " + planeta.getNombre());
    planeta.listarContinentes();
}
}
