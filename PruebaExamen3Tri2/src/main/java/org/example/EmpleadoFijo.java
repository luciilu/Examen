package org.example;

public class EmpleadoFijo extends Empleado{


    private double complemento;


    public EmpleadoFijo(int id, String nombre, String departamento, double salarioBase, double complemento) {
        super(id, nombre, departamento, salarioBase);
        this.complemento = complemento;
    }

    @Override
    public double calcularSalario() {
        return salarioBase+complemento;
    }

    @Override
    public String getTipo() {
        return "FIJO";
    }

    @Override
    public String toString() {
        return id+" - "+nombre+" - "+departamento+" - "+salarioBase+" - "+complemento;
    }


    @Override
    public double getComplemento() {
        return complemento;
    }

    @Override
    public int getMesesContrato() {
        return 0;
    }
}
