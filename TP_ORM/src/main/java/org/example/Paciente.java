package org.example;
import jakarta.persistence.*;

import java.util.ArrayList;

@Entity
@Table(name = "pacientes")
public class Paciente extends Persona {


    private int nroSocio;

    @OneToMany(mappedBy = "paciente")
    private ArrayList<Turno> turno = new ArrayList<>();

    @OneToOne
    @JoinTable(name = "idHistoriaClinica")
    private HistoriaClinica historiaClinica;

    public Paciente(String nombre, String apellido, long dni, int nroSocio) {
        super(nombre, apellido, dni);
        this.nroSocio = nroSocio;
    }

    public int getNroSocio() {
        return nroSocio;
    }

    public void setNroSocio(int nroSocio) {
        this.nroSocio = nroSocio;
    }

    public ArrayList<Turno> getTurno() {
        return turno;
    }

    public void setTurno(ArrayList<Turno> turno) {
        this.turno = turno;
    }

    public HistoriaClinica getHistoriaClinica() {
        return historiaClinica;
    }

    public void setHistoriaClinica(HistoriaClinica historiaClinica) {
        this.historiaClinica = historiaClinica;
    }
}
