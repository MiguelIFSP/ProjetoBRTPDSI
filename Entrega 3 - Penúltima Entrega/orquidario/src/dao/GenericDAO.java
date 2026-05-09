/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import java.util.List;

/**
 * Classe responsável por abstrair e centralizar as operações de acesso a dados (CRUD)
 * utilizando o JPA (Java Persistence API) e o Hibernate.
 * Implementa o padrão Generic DAO, permitindo que qualquer classe de entidade (Model) 
 * utilize este mesmo código para realizar operações no banco de dados, evitando repetição.
 *
 * @param <T> O tipo da classe de entidade (Model) que este DAO irá manipular.
 */
public class GenericDAO<T> {

    /**
     * Fábrica de gerenciadores de entidade (EntityManagerFactory).
     * O EntityManagerFactory é um recurso "pesado" e custoso para o sistema, por isso 
     * é declarado como estático (static) e final, sendo instanciado apenas uma vez 
     * com as configurações definidas no arquivo persistence.xml (orquidarioPU).
     */
    private static final EntityManagerFactory emf = Persistence.createEntityManagerFactory("orquidarioPU");
    
    /**
     * Referência para a classe específica que está sendo manipulada pela instância do DAO.
     */
    private Class<T> classe;

    /**
     * Construtor da classe GenericDAO.
     * * @param classe O .class da entidade que será gerenciada (ex: Usuario.class, Semente.class).
     * Necessário para que o JPA saiba em qual tabela realizar as operações.
     */
    public GenericDAO(Class<T> classe) {
        this.classe = classe;
    }

    /**
     * Cria e retorna um novo gerenciador de entidades (EntityManager).
     * Deve ser criado um novo para cada transação com o banco de dados e fechado em seguida.
     * * @return Uma nova instância de EntityManager.
     */
    private EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    /**
     * Insere um novo registro no banco de dados (Create).
     * Abre uma transação, persiste a entidade e realiza o commit. Em caso de erro, 
     * realiza o rollback para desfazer a operação e evitar dados corrompidos.
     * * @param entidade O objeto preenchido que será salvo no banco.
     * @throws RuntimeException Se ocorrer alguma falha de banco de dados ou violação de restrição (ex: CPF duplicado).
     */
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

    /**
     * Atualiza um registro existente no banco de dados (Update).
     * Utiliza o método merge do JPA para mesclar as alterações do objeto em memória 
     * com o registro já existente no banco.
     * * @param entidade O objeto contendo as informações atualizadas. Deve possuir o ID preenchido.
     * @throws RuntimeException Se ocorrer alguma falha durante a atualização.
     */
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

    /**
     * Remove um registro do banco de dados (Delete) com base no seu identificador.
     * Primeiro realiza uma busca para garantir que a entidade existe, e então a remove.
     * * @param id O identificador único (Chave Primária) do registro a ser removido.
     * @throws RuntimeException Se ocorrer alguma falha durante a exclusão.
     */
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

    /**
     * Busca um registro específico no banco de dados utilizando a sua Chave Primária.
     * * @param id O identificador único do registro que se deseja buscar.
     * @return O objeto populado com os dados do banco, ou null se não for encontrado.
     */
    public T buscarPorId(Object id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(classe, id);
        } finally {
            em.close();
        }
    }

    /**
     * Busca e retorna todos os registros da tabela correspondente à classe gerenciada.
     * Utiliza a linguagem JPQL (Java Persistence Query Language) para montar a consulta dinâmica.
     * * @return Uma lista contendo todos os registros encontrados no banco de dados para esta entidade.
     */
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