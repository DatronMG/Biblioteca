
package controladores;

import java.io.Serializable;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import logica.cliente;

public class clienteJpaController implements Serializable {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("bibliotecaPU");

    public void Crear(cliente es) { //clase para crear 
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.persist(es);
        em.getTransaction().commit();
        em.close();
    }

    public void Actualizar(cliente es) { //clase para actualizar
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.merge(es);
        em.getTransaction().commit();
        em.close();
    }

    public void eliminar(Integer id) { //clase para eliminar
        EntityManager em = emf.createEntityManager();
        cliente es = em.find(cliente.class,id);
        if (es != null) {
            em.getTransaction().begin();
            em.remove(es);
            em.getTransaction().commit();
        }
        em.close();
    }

    public List<cliente> listar() { //clase para enlistar
        EntityManager em = emf.createEntityManager();
        List<cliente> lista = em.createQuery("select j from cliente j", cliente.class).getResultList();
        em.close();
        return lista;
    }
    
    public cliente findCliente(Integer id) { //buscador por id 
        EntityManager em = emf.createEntityManager();
        cliente clientes = null;
        clientes = em.find(cliente.class, id);
        em.close();
        return clientes;
    }
    
    public cliente buscarPorId(int id) {
        EntityManager em = emf.createEntityManager();
        cliente c = em.find(cliente.class, id);
        em.close();
        return c;
    }
    
    public List<cliente> buscarPorTitulo(String nombre) {
        EntityManager em = emf.createEntityManager();
        List<cliente> lista = em.createQuery(
                "select l from cliente l where l.nombre like :nombre", cliente.class)
                .setParameter("nombre", "%" + nombre + "%") 
                .getResultList();
        em.close();
        return lista;
    }
}
