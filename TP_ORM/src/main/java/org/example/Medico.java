package org.example;

import jakarta.persistence.*;

import java.util.ArrayList;

@Entity
@Table(name = "medicos")
public class Medico extends Persona{

    @Column(nullable = false)
    private int matricula;
    @Column(nullable = false)
    private long celular;
    @ManyToMany(cascade = CascadeType.ALL)
    @JoinTable(
            name = "medico_especialidad",
            joinColumns = @JoinColumn(name = "idMedico"),
            inverseJoinColumns = @JoinColumn(name = "idEspecialidad")
    )
    private ArrayList<Especialidad> especialidades = new ArrayList<>();

    @OneToMany(mappedBy = "medico")  //Aca solo ponemos mappedBy y hacemos referencia a medico
    private ArrayList<Turno> turnos = new ArrayList<>();

    public Medico(){

    }

    public Medico(String nombre, String apellido, long dni, int matricula, long celular) {
        super(nombre, apellido, dni);
        this.matricula = matricula;
        this.celular = celular;
    }

    public int getMatricula() {
        return matricula;
    }
    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }

    public long getCelular() {
        return celular;
    }

    public void setCelular(long celular) {
        this.celular = celular;
    }

    public ArrayList<Especialidad> getEspecialidades() {
        return especialidades;
    }

    public void setEspecialidades(ArrayList<Especialidad> especialidades) {
        this.especialidades = especialidades;
    }

    public void addEspecialidad(Especialidad especialidad) {
        if(this.especialidades == null)
            this.especialidades = new ArrayList<Especialidad>();
        this.especialidades.add(especialidad);
    }

    public ArrayList<Turno> getTurnos() {
        return turnos;
    }

    public void setTurnos(ArrayList<Turno> turnos) {
        this.turnos = turnos;
    }
}
