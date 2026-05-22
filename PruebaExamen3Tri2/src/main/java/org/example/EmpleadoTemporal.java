package org.example;

public class EmpleadoTemporal extends Empleado{

    private int mesesContrato;

    public EmpleadoTemporal(int id, String nombre, String departamento, double salarioBase, int mesesContrato) {
        super(id, nombre, departamento, salarioBase);
        this.mesesContrato = mesesContrato;
    }


    @Override
    public double calcularSalario() {
        if (mesesContrato>=6)
            return salarioBase;

        return salarioBase-100;
    }

    @Override
    public String getTipo() {
        return "TEMPORAL";
    }

    @Override
    public String toString() {
        return id+" - "+nombre+" - "+departamento+" - "+salarioBase+" - "+mesesContrato;
    }

    @Override
    public double getComplemento() {
        return 0;
    }


    public int getMesesContrato(){
        return mesesContrato;
    }
}
