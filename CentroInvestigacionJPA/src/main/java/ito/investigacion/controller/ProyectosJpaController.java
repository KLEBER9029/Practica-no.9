package ito.investigacion.controller;

import ito.investigacion.pojos.Proyectos;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;
import java.util.List;

public class ProyectosJpaController {

    private final EntityManagerFactory emf;

    public ProyectosJpaController() {
        this.emf = Persistence.createEntityManagerFactory("CentroInvestigacionPU");
    }

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void crear(Proyectos proyecto) {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(proyecto);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }

    public Proyectos buscar(Integer id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Proyectos.class, id);
        } finally {
            em.close();
        }
    }

    public List<Proyectos> listarTodos() {
        EntityManager em = getEntityManager();
        try {
            TypedQuery<Proyectos> query = em.createQuery("SELECT p FROM Proyectos p ORDER BY p.idProyecto", Proyectos.class);
            return query.getResultList();
        } finally {
            em.close();
        }
    }

    public void editar(Proyectos proyecto) {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(proyecto);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }

    public void eliminar(Integer id) {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            Proyectos proyecto = em.getReference(Proyectos.class, id);
            em.remove(proyecto);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }

    public void cerrar() {
        if (emf != null && emf.isOpen()) {
            emf.close();
        }
    }
}