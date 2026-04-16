package com.nomina.util; // Debe coincidir con la carpeta 'util'

public class ExcepcionValidacion extends Exception {
    public ExcepcionValidacion(String mensaje) {
        super(mensaje);
    }
}