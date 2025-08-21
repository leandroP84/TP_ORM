package org.example;

import jakarta.persistence.*;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
@Table(name = "personas")
public abstract class Persona {
    @Id                 //ID y GENERATEDVALUE en la clase padre
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idPersona;
    @Column(nullable = false) //Solo lo ponemos si hay una condicion
    private String nombre;
    @Column(nullable = false)
    private String apellido;
    @Column(nullable = false)
    private long dni;
    @OneToOne
    @JoinColumn (name = "domicilio_id") //Solo va de una parte de esta forma y en la otra solo hacemos referencia con mappedBy
    Domicilio domicilio;

    public Persona(){

    }

    public Persona(String nombre, String apellido, long dni) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.dni = dni;
    }

    public int getIdPersona() {
        return idPersona;
    }

    public void setIdPersona(int idPersona) {
        this.idPersona = idPersona;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public long getDni() {
        return dni;
    }

    public void setDni(long dni) {
        this.dni = dni;
    }

    public Domicilio getDomicilio() {
        return domicilio;
    }

    public void setDomicilio(Domicilio domicilio) {
        this.domicilio = domicilio;
    }
}