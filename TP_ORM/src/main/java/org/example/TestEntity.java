package org.example;

import jakarta.persistence.*;

@Entity
@Table(name = "test_entity")
public class TestEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String mensaje;

    public TestEntity() {}
    public TestEntity(String mensaje) {
        this.mensaje = mensaje;
    }
    public String getMensaje() { return mensaje; }
    public void setMensaje(String mensaje) { this.mensaje = mensaje; }
}
