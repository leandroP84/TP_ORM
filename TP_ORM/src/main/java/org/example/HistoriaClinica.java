package org.example;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;

@Entity
@Table(name = "historiasClinicas")
public class HistoriaClinica {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idHistoriaClinica;

    private LocalDate fechaAlta;

    @Column
    private int numero;
    @OneToOne(mappedBy = "historiaClinica")
    private Paciente paciente;
    @OneToMany(mappedBy = "historiaClinica")
    private ArrayList<DetalleHistoriaClinica> detalleHistoriaClinicas = new ArrayList<>();

    public HistoriaClinica(LocalDate fechaAlta, int numero) {
        this.fechaAlta = fechaAlta;
        this.numero = numero;
    }

    public LocalDate getFechaAlta() {
        return fechaAlta;
    }

    public void setFechaAlta(LocalDate fechaAlta) {
        this.fechaAlta = fechaAlta;
    }

    public int getIdHistoriaClinica() {
        return idHistoriaClinica;
    }

    public void setIdHistoriaClinica(int idHistoriaClinica) {
        this.idHistoriaClinica = idHistoriaClinica;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public void setPaciente(Paciente paciente) {
        this.paciente = paciente;
    }

    public ArrayList<DetalleHistoriaClinica> getDetalleHistoriaClinicas() {
        return detalleHistoriaClinicas;
    }

    public void setDetalleHistoriaClinicas(ArrayList<DetalleHistoriaClinica> detalleHistoriaClinicas) {
        this.detalleHistoriaClinicas = detalleHistoriaClinicas;
    }
}
