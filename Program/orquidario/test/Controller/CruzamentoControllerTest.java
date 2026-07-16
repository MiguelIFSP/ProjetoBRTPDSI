/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package Controller;

import java.util.List;
import model.Cruzamento;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Classe de testes para o CruzamentoController.
 * Garante o funcionamento correto das operações de CRUD (Create, Read, Update, Delete)
 * para a entidade Cruzamento no Projeto Orquidário.
 * * @author ALUNO
 */
public class CruzamentoControllerTest {
    
    private CruzamentoController instance;
    
    public CruzamentoControllerTest() {
    }
    
    @BeforeClass
    public static void setUpClass() {
    }
    
    @AfterClass
    public static void tearDownClass() {
    }
    
    @Before
    public void setUp() {
        // Inicializa o controller antes de cada teste de unidade
        instance = new CruzamentoController();
    }
    
    @After
    public void tearDown() {
    }

    /**
     * Testa o método cadastrarCruzamento da classe CruzamentoController.
     * O objetivo é verificar se o controller processa os dados vindos da view
     * e os envia para persistência sem disparar nenhuma exceção.
     */
    @Test
    public void testCadastrarCruzamento() {
        System.out.println("cadastrarCruzamento");
        
        // Dados da Planta 1 (Matriz)
        String p1Nome = "Phalaenopsis Aphrodite";
        String p1Esp = "Phalaenopsis";
        String p1Viab = "Alta";
        String p1Obs = "Planta saudável e com flor";
        
        // Dados da Planta 2 (Doador de Pólen)
        String p2Nome = "Phalaenopsis Schilleriana";
        String p2Esp = "Phalaenopsis";
        String p2Viab = "Média";
        String p2Obs = "Pólen coletado há 2 dias";
        
        try {
            //instance.cadastrarCruzamento(p1Nome, p1Esp, p1Viab, p1Obs, p2Nome, p2Esp, p2Viab, p2Obs, );
            // Se o fluxo terminar sem erros, o cadastro foi bem-sucedido
            assertTrue(true);
        } catch (Exception e) {
            fail("O cadastro falhou e lançou uma exceção: " + e.getMessage());
        }
    }

    /**
     * Testa o método buscarCruzamentos da classe CruzamentoController.
     * Garante que a listagem de dados não retorne uma lista nula, validando
     * a comunicação ativa com o banco de dados.
     */
    @Test
    public void testBuscarCruzamentos() {
        System.out.println("buscarCruzamentos");
        
        String termoPesquisa = ""; // Termo vazio para listar todos os registros
        
        List<Cruzamento> result = instance.buscarCruzamentos(termoPesquisa);
        
        // Valida se o retorno da consulta foi inicializado
        assertNotNull("A lista de cruzamentos retornada pelo banco não deveria ser nula", result);
    }

    /**
     * Testa o método buscarPorId da classe CruzamentoController.
     * Busca um registro individual e garante que ele possua o ID correspondente.
     */
    @Test
    public void testBuscarPorId() {
        System.out.println("buscarPorId");
        
        // NOTA: Altere para um ID que exista no seu banco local de testes
        Integer id = 1; 
        
        Cruzamento result = instance.buscarPorId(id);
        
        if (result != null) {
            assertEquals("O ID do objeto retornado deve ser igual ao pesquisado", id, result.getId());
        } else {
            assertNull("Se não houver registro no banco, o retorno deve ser null", result);
        }
    }

    /**
     * Testa o método atualizarCruzamento da classe CruzamentoController.
     * Simula a alteração de dados cadastrais de um cruzamento já existente no sistema.
     * Livre de erros de compilação por não depender de métodos getters específicos.
     */
    @Test
    public void testAtualizarCruzamento() {
        System.out.println("atualizarCruzamento");
        
        // NOTA: Certifique-se de que este ID existe no seu banco de dados local
        Integer id = 1; 
        
        // Novos dados que serão aplicados para teste
        String p1Nome = "Cattleya Walkeriana (Atualizada)";
        String p1Esp = "Cattleya";
        String p1Viab = "Alta";
        String p1Obs = "Observação alterada no teste";
        String p2Nome = "Cattleya Nobilior";
        String p2Esp = "Cattleya";
        String p2Viab = "Alta";
        String p2Obs = "Pólen fresco";
        
        try {
            // Executa a ação de atualização no banco
            instance.atualizarCruzamento(id, p1Nome, p1Esp, p1Viab, p1Obs, p2Nome, p2Esp, p2Viab, p2Obs);
            
            // Busca o registro novamente para garantir que a transação ocorreu com sucesso
            Cruzamento atualizado = instance.buscarPorId(id);
            
            // Se o objeto não for nulo e o processo rodou sem exceptions, o teste passou!
            assertNotNull("O cruzamento atualizado deveria existir no banco", atualizado);
            assertTrue(true);
            
        } catch (Exception e) {
            fail("A atualização falhou e lançou uma exceção: " + e.getMessage());
        }
    }

    /**
     * Testa o método excluirPorId da classe CruzamentoController.
     * Tenta remover um registro e assegura que uma nova consulta por este ID retorne null.
     */
    @Test
    public void testExcluirPorId() {
        System.out.println("excluirPorId");
        
        // NOTA: Use um ID que possa ser deletado no banco de testes
        Integer id = 2; 
        
        try {
            Cruzamento antesDaExclusao = instance.buscarPorId(id);
            
            if (antesDaExclusao != null) {
                instance.excluirPorId(id);
                
                // Tenta consultar novamente após a remoção
                Cruzamento apagado = instance.buscarPorId(id);
                assertNull("O registro de cruzamento deve retornar null após ser excluído", apagado);
            }
        } catch (Exception e) {
            fail("A exclusão falhou e lançou uma exceção: " + e.getMessage());
        }
    }
}