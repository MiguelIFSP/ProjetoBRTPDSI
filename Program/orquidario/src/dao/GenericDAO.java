/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import java.util.List;

    public class GenericDAO<T> {

    // O EntityManagerFactory é custoso para o sistema, por isso criamos como estático 
    // para ser instanciado apenas uma vez com as configurações do persistence.xml
    private static final EntityManagerFactory emf = Persistence.createEntityManagerFactory("orquidarioPU");
    
    private Class<T> classe;

    public GenericDAO(Class<T> classe) {
        this.classe = classe;
    }

    // Cria um novo gerenciador de entidades para cada transação
    private EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void salvar(T entidade) {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(entidade);
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    public void atualizar(T entidade) {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(entidade);
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    public void deletar(Object id) {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            T entidade = em.find(classe, id);
            if (entidade != null) {
                em.remove(entidade);
            }
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    public T buscarPorId(Object id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(classe, id);
        } finally {
            em.close();
        }
    }

    public List<T> listarTodos() {
        EntityManager em = getEntityManager();
        try {
            // JPQL para buscar todos os registros da entidade informada
            return em.createQuery("FROM " + classe.getName(), classe).getResultList();
        } finally {
            em.close();
        }
    }
}