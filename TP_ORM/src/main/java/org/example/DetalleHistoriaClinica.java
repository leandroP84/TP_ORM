package org.example;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "detalleshistoriaclinica")
public class DetalleHistoriaClinica {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idDetalleHistoriaClinica;
    @Column
    private LocalDate fecha;
    @Column
    private String sintomas;
    @Column
    private String observaciones;
    @Column
    private String diagnostico;

    @ManyToOne
    @JoinTable(name = "idHistoriaClinica")
    private HistoriaClinica historiaClinica;

    public DetalleHistoriaClinica(LocalDate fecha, String sintomas, String observaciones, String diagnostico) {
        this.fecha = fecha;
        this.sintomas = sintomas;
        this.observaciones = observaciones;
        this.diagnostico = diagnostico;
    }

    public int getIdDetalleHistoriaClinica() {
        return idDetalleHistoriaClinica;
    }

    public void setIdDetalleHistoriaClinica(int idDetalleHistoriaClinica) {
        this.idDetalleHistoriaClinica = idDetalleHistoriaClinica;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public String getSintomas() {
        return sintomas;
    }

    public void setSintomas(String sintomas) {
        this.sintomas = sintomas;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public String getDiagnostico() {
        return diagnostico;
    }

    public void setDiagnostico(String diagnostico) {
        this.diagnostico = diagnostico;
    }

    public HistoriaClinica getHistoriaClinica() {
        return historiaClinica;
    }

    public void setHistoriaClinica(HistoriaClinica historiaClinica) {
        this.historiaClinica = historiaClinica;
    }
}
