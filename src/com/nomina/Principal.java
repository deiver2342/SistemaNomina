package com.nomina;

import com.nomina.modelo.*;
import com.nomina.servicio.ServicioNomina;
import com.nomina.util.ExcepcionValidacion;

public class Principal {
    public static void main(String[] args) {
        ServicioNomina servicio = new ServicioNomina();

        Empleado e1 = new EmpleadoAsalariado("Juan", "1", 6, 3000000);
        Empleado e2 = new EmpleadoPorHoras("Ana", "2", 2, 45, 25000, true);
        Empleado e3 = new EmpleadoPorComision("Luis", "3", 4, 1500000, 25000000, 0.10);
        Empleado e4 = new EmpleadoTemporal("Sofia", "4", 1, 2000000);

        try {
            System.out.println("--- REPORTE DE NÓMINA COMPLETO ---");

            System.out.println("1. EMPLEADO ASALARIADO:");
            servicio.imprimirNomina(e1);
            System.out.println("-----------------------");

            System.out.println("2. EMPLEADO POR HORAS:");
            servicio.imprimirNomina(e2);
            System.out.println("-----------------------");

            System.out.println("3. EMPLEADO POR COMISIÓN:");
            servicio.imprimirNomina(e3);
            System.out.println("-----------------------");

            System.out.println("4. EMPLEADO TEMPORAL:");
            servicio.imprimirNomina(e4);
            System.out.println("-----------------------");

        } catch (ExcepcionValidacion e) {
            System.err.println("Error detectado: " + e.getMessage());
        }
    }
}