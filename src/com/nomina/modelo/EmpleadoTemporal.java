package com.nomina.modelo;

public class EmpleadoTemporal extends Empleado {
    private double salarioMensual;

    public EmpleadoTemporal(String nombre, String documento, int aniosEnEmpresa,
            double salarioMensual) {
        super(nombre, documento, aniosEnEmpresa);
        this.salarioMensual = salarioMensual;
    }

    @Override
    public double getSalarioBruto() {
        return salarioMensual;
    }
}