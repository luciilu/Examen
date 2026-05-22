package org.example;

public abstract class Empleado {


    protected int id;
    protected String nombre;
    protected String departamento;
    protected double salarioBase;


    public Empleado(int id, String nombre, String departamento, double salarioBase) {
        this.id = id;
        this.nombre = nombre;
        this.departamento = departamento;
        this.salarioBase = salarioBase;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public double getSalarioBase() {
        return salarioBase;
    }

    public void setSalarioBase(double salarioBase) {
        this.salarioBase = salarioBase;
    }
    //Para poder devolver 0 por que no tienen este atributo
    public abstract double getComplemento();
    public abstract int getMesesContrato();

    public abstract double calcularSalario();

    public abstract String getTipo();

    public abstract String toString();
}
