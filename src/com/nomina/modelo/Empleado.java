package com.nomina.modelo;

public abstract class Empleado {
    protected String nombre;
    protected String documento;
    protected int aniosEnEmpresa;

    public Empleado(String nombre, String documento, int aniosEnEmpresa) {
        this.nombre = nombre;
        this.documento = documento;
        this.aniosEnEmpresa = aniosEnEmpresa;
    }

    public String getNombre() {
        return nombre;
    }

    public abstract double getSalarioBruto();

    public double getDescuentoSaludPension() {
        return getSalarioBruto() * 0.04;
    }

    public double getDescuentoARL() {
        return getSalarioBruto() * 0.01;
    }

    public double getTotalDescuentos() {
        return getDescuentoSaludPension() + getDescuentoARL();
    }

    public double getSalarioNeto() {
        double neto = getSalarioBruto() - getTotalDescuentos();
        return Math.max(neto, 0);
    }
}