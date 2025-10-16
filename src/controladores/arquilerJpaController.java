package controladores;

import java.io.Serializable;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import logica.arquiler;

public class arquilerJpaController implements Serializable {

    EntityManagerFactory emf = Persistence.createEntityManagerFactory("bibliotecaPU");

    public void Crear(arquiler es) { //clase para crear 
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.persist(es);
        em.getTransaction().commit();
        em.close();
    }

    public void Actualizar(arquiler es) { //clase para actualizar
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.merge(es);
        em.getTransaction().commit();
        em.close();
    }

    public void eliminar(Integer id) { //clase para eliminar
        EntityManager em = emf.createEntityManager();
        arquiler es = em.find(arquiler.class, id);
        em.getTransaction().begin();
        em.remove(es);
        em.getTransaction().commit();
        em.close();
    }

    public List<arquiler> listar() { //clase para enlistar
        EntityManager em = emf.createEntityManager();
        List<arquiler> lista = em.createQuery("select j from arquiler j", arquiler.class).getResultList();
        em.close();
        return lista;
    }

    public arquiler findArquiler(Integer id) { //buscador por id 
        EntityManager em = emf.createEntityManager();
        arquiler arquileres = null;
        arquileres = em.find(arquiler.class, id);
        em.close();
        return arquileres;
    }

    public List<arquiler> buscarPorTitulo(String nombre) {
        EntityManager em = emf.createEntityManager();
        List<arquiler> lista = em.createQuery(
                "select l from arquiler l where l.nombre like :nombre", arquiler.class)
                .setParameter("nombre", "%" + nombre + "%")
                .getResultList();
        em.close();
        return lista;
    }

    public List<arquiler> buscarPorNombreCliente(String nombre) {
        EntityManager em = emf.createEntityManager();
        List<arquiler> lista = em.createQuery(
                "select a from arquiler a where a.clientes.nombre like :nombre", arquiler.class)
                .setParameter("nombre", "%" + nombre + "%")
                .getResultList();
        em.close();
        return lista;
    }
}
