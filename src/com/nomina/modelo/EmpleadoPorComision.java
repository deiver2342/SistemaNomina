package com.nomina.modelo;

public class EmpleadoPorComision extends Empleado {
    private double salarioBase;
    private double ventas;
    private double porcentajeComision;

    public EmpleadoPorComision(String nombre, String documento, int aniosEnEmpresa,
            double salarioBase, double ventas, double porcentajeComision) {
        super(nombre, documento, aniosEnEmpresa);
        this.salarioBase = salarioBase;
        this.ventas = ventas;
        this.porcentajeComision = porcentajeComision;
    }

    @Override
    public double getSalarioBruto() {
        double comision = ventas * porcentajeComision;
        double bono = ventas > 20_000_000 ? ventas * 0.03 : 0;
        return salarioBase + comision + bono;
    }

    public double getBonoAlimentacion() {
        return 1_000_000;
    }
}