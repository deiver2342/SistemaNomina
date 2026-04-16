package com.nomina.servicio;

import com.nomina.modelo.*;
import com.nomina.util.ExcepcionValidacion;

public class ServicioNomina {

    public void validar(Empleado empleado) throws ExcepcionValidacion {
        if (empleado.getSalarioBruto() < 0) {
            throw new ExcepcionValidacion("Salario inválido");
        }
    }

    public void imprimirNomina(Empleado empleado) throws ExcepcionValidacion {
        validar(empleado);

        System.out.println("Empleado: " + empleado.getNombre());
        System.out.println("Salario bruto: " + empleado.getSalarioBruto());
        System.out.println("Descuentos: " + empleado.getTotalDescuentos());
        System.out.println("Salario neto: " + empleado.getSalarioNeto());
    }
}