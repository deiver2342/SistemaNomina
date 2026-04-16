package com.nomina.modelo;

public class EmpleadoPorHoras extends Empleado {
    private double horasTrabajadas;
    private double tarifaHora;
    private boolean aceptaFondo;

    public EmpleadoPorHoras(String nombre, String documento, int aniosEnEmpresa,
            double horasTrabajadas, double tarifaHora, boolean aceptaFondo) {
        super(nombre, documento, aniosEnEmpresa);
        this.horasTrabajadas = horasTrabajadas;
        this.tarifaHora = tarifaHora;
        this.aceptaFondo = aceptaFondo;
    }

    @Override
    public double getSalarioBruto() {
        double horasNormales = Math.min(horasTrabajadas, 40);
        double horasExtras = Math.max(horasTrabajadas - 40, 0);
        return (horasNormales * tarifaHora) + (horasExtras * tarifaHora * 1.5);
    }

    public double getFondoAhorro() {
        if (aniosEnEmpresa > 1 && aceptaFondo) {
            return getSalarioBruto() * 0.02;
        }
        return 0;
    }
}