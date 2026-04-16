package com.nomina.modelo;

public class EmpleadoAsalariado extends Empleado {
    private double salarioMensual;

    public EmpleadoAsalariado(String nombre, String documento, int aniosEnEmpresa, double salarioMensual) {
        super(nombre, documento, aniosEnEmpresa);
        this.salarioMensual = salarioMensual;
    }

    @Override
    public double getSalarioBruto() {
        double bono = 0;
        if (aniosEnEmpresa > 5) {
            bono = salarioMensual * 0.10;
        }
        return salarioMensual + bono;
    }

    public double getBonoAlimentacion() {
        return 1_000_000;
    }
}