package org.example;

import jakarta.persistence.*;

@Entity
@Table(name = "empleados")
public class Empleado extends Persona{

    private int nroLegajo;

    private double sueldo;

    public double getSueldo() {
        return sueldo;
    }

    public void setSueldo(double sueldo) {
        this.sueldo = sueldo;
    }

    public int getNroLegajo() {
        return nroLegajo;
    }

    public void setNroLegajo(int nroLegajo) {
        this.nroLegajo = nroLegajo;
    }

    public Empleado(String nombre, String apellido, long dni, int nroLegajo, double sueldo) {
        super( nombre, apellido, dni);
        this.nroLegajo = nroLegajo;
        this.sueldo = sueldo;
    }


}
