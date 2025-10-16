package controladores;

import java.io.Serializable;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import logica.libro;

public class libroJpaController implements Serializable {

    EntityManagerFactory emf = Persistence.createEntityManagerFactory("bibliotecaPU");

    public void Crear(libro es) { //clase para crear 
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.persist(es);
        em.getTransaction().commit();
        em.close();
    }

    public void Actualizar(libro es) { //clase para actualizar
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.merge(es);
        em.getTransaction().commit();
        em.close();
    }

    public void eliminar(Integer id) { //clase para eliminar
        EntityManager em = emf.createEntityManager();
        libro es = em.find(libro.class,id);
        if (es != null) {
            em.getTransaction().begin();
            em.remove(es);
            em.getTransaction().commit();
        }
        em.close();
    }

    public List<libro> listar() { //clase para enlistar
        EntityManager em = emf.createEntityManager();
        List<libro> lista = em.createQuery("select j from libro j",libro.class).getResultList();
        em.close();
        return lista;
    }
    
        public libro findLibro(Integer id) { //buscador por id 
        EntityManager em = emf.createEntityManager();
        libro libros = null;
        libros = em.find(libro.class, id);
        em.close();
        return libros;
    }
        
    public libro buscarPorId(int id) {
        EntityManager em = emf.createEntityManager();
        libro l = em.find(libro.class, id);
        em.close();
        return l;
    }
    
    public List<libro> buscarPorTitulo(String titulo) {
    EntityManager em = emf.createEntityManager();
    List<libro> lista = em.createQuery(
            "select l from libro l where l.titulo like :titulo", libro.class)
            .setParameter("titulo", "%" + titulo + "%") // búsqueda parcial
            .getResultList();
    em.close();
    return lista;
}
}
