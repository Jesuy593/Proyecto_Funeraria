
package dao;

import modelo.Cliente;
import util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class ClienteDAO {
    
    // CREATE
    public void guardar(Cliente cliente) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        
        System.out.println("guardado cliente");
        
        session.save(cliente);
        
        tx.commit();
        
        System.out.println("Cliente guardado en BD");
        session.close();
    }
    
    // READ
    public List<Cliente> listar(){
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Cliente> lista = session.createQuery("from Cliente", Cliente.class).list();
        session.close();
        return lista;
    }
    
    //UPDATE
    public void actualizar(Cliente cliente) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        
        session.update(cliente);
        
        tx.commit();
        session.close();
    }
    
    // DELETE
    public void eliminar(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        
        Cliente cliente = session.get(Cliente.class, id);
        if (cliente != null) {
            session.delete(cliente);
        }
        
        tx.commit();
        session.close();
    }
    
}
