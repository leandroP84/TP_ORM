package org.example;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;

import java.time.LocalDate;
import java.util.Date;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        /*Session session = HibernateUtil.getSessionFactory().openSession();
        System.out.println("Conexión OK 🎉");
        session.close();*/
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = null;

        try {
            tx = session.beginTransaction();

            // --- Crear Domicilios ---
            Domicilio domPaciente = new Domicilio("las heras","Independencia",123);
            // --- Crear Paciente ---
            Paciente paciente = new Paciente("Fran","Mestre",231233,19);
            paciente.setNombre("Juan");
            paciente.setApellido("Gomez");
            paciente.setDni(12345678L);
            paciente.setNroSocio(1001);
            paciente.setDomicilio(domPaciente);

            HistoriaClinica hc = new HistoriaClinica(LocalDate.now(),123);
            hc.setNumero(1);
            hc.setFechaAlta(LocalDate.now());

            DetalleHistoriaClinica detalle = new DetalleHistoriaClinica(LocalDate.now(),"asdasd","213123","bien");
            detalle.setFecha(LocalDate.now());
            detalle.setSintomas("Dolor de cabeza");
            detalle.setDiagnostico("Migraña");
            detalle.setObservaciones("Descanso recomendado");
            detalle.setHistoriaClinica(hc);

            hc.getDetalleHistoriaClinicas().add(detalle);
            paciente.setHistoriaClinica(hc);


            Especialidad esp = new Especialidad(1,"Pediatra");
// --- Crear Medico ---
            Medico medico = new Medico("lea","paredes",371923,123,261258290);
            medico.addEspecialidad(esp);

            // --- Crear Empleado ---
            Empleado empleado = new Empleado("Franco","Castro",47103,123,23.0);


            // --- Persistir todo ---
            session.persist(medico);

            tx.commit();
            System.out.println("Datos guardados correctamente.");

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        } finally {
            session.close();
            HibernateUtil.getSessionFactory().close();
        }
        /*Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        Domicilio domicilio = new Domicilio(1,"las heras","san martin",123);
        Empleado empleado = new Empleado(1, "lea","a",2123,123,2.0);
        session.persist(domicilio);
        session.persist(empleado);
        tx.commit();
        session.close();*/
    }
}