package com.empresa.personas.service;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.empresa.personas.dto.PersonaResumenDTO;
import com.empresa.personas.util.HibernateUtil;

public class PantallaServiceHibernate {

    public List<PersonaResumenDTO> obtenerCantidadPorTipoDocumento() {
        String hql = "SELECT new com.empresa.personas.dto.PersonaResumenDTO(p.tipoDocumento, count(p), null, 0) "
                    + "FROM Persona p GROUP BY p.tipoDocumento";

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(hql, PersonaResumenDTO.class).list();
        }
    }

    public List<PersonaResumenDTO> obtenerSalarioPromedioPorEstadoYTipo() {
        String hql = "SELECT new com.empresa.personas.dto.PersonaResumenDTO(p.tipoDocumento, 0, p.estado, avg(p.salario)) "
                    + "FROM Persona p GROUP BY p.estado, p.tipoDocumento";

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(hql, PersonaResumenDTO.class).list();
        }
    }

    public int actualizarSalarioSolterosNuip() {
        String hql = "UPDATE Persona p SET p.salario = p.salario * 1.08 "
                    + "WHERE p.estado = 'Soltero' AND p.tipoDocumento = 'NUIP'";

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        try {
            int filas = session.createQuery(hql).executeUpdate();
            tx.commit();
            return filas;
        } catch (RuntimeException e) {
            tx.rollback();
            throw e;
        } finally {
            session.close();
        }
    }
}
