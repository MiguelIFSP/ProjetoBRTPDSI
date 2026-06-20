/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */

package Controller;

import java.time.LocalDate;
import java.util.List;
import model.Semente;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Testes para SementeController.
 * Realiza operações de CRUD e controle de estoque de sementes no banco de dados.
 * author Miguel
 */
public class SementeControllerTest {
    
    public SementeControllerTest() {
    }

    /**
     * Test of cadastrarSemente method, of class SementeController.
     * Registra uma nova semente com dados de espécie e quantidade iniciais.
     */
    @Test
    public void testCadastrarSemente() throws Exception {
        System.out.println("cadastrarSemente");
        String nome = "Semente de Orquídea Rara";
        String especie = "Cattleya walkeriana";
        Integer quantidade = 50;
        LocalDate dataColeta = LocalDate.now();
        String origem = "Laboratório Central";
        String viabilidade = "80%";
        byte[] foto = null; // Adicionado para cobrir o novo parâmetro de imagem
        
        SementeController instance = new SementeController();
        // Adicionado a variável 'foto' no final
        instance.cadastrarSemente(nome, especie, quantidade, dataColeta, origem, viabilidade, foto);
    }

    /**
     * Test of listarSementes method, of class SementeController.
     * Garante que o retorno da listagem não seja nulo.
     */
    @Test
    public void testListarSementes() {
        System.out.println("listarSementes");
        SementeController instance = new SementeController();
        List<Semente> result = instance.listarSementes();
        assertNotNull("A lista de sementes deve ser retornada (mesmo que vazia)", result);
    }

    /**
     * Test of atualizarSemente method, of class SementeController.
     * Altera as informações de uma semente já existente.
     */
    @Test
    public void testAtualizarSemente() throws Exception {
        System.out.println("atualizarSemente");
        SementeController instance = new SementeController();
        List<Semente> lista = instance.listarSementes();
        
        if (!lista.isEmpty()) {
            Semente s = lista.get(0);
            // CORREÇÃO: Adicionado o 'null' no final para o parâmetro de foto!
            instance.atualizarSemente(s.getId(), "Nome Editado", s.getEspecie(), 100, s.getDataColeta(), s.getOrigem(), "95%", null);
        } else {
            System.out.println("Pulei atualizar: Nenhuma semente no banco.");
        }
    }

    /**
     * Test of excluirSemente method, of class SementeController.
     * Remove uma semente do banco de dados através do ID.
     */
    @Test
    public void testExcluirSemente() throws Exception {
        System.out.println("excluirSemente");
        SementeController instance = new SementeController();
        List<Semente> lista = instance.listarSementes();
        
        if (!lista.isEmpty()) {
            instance.excluirSemente(lista.get(0).getId());
        } else {
            System.out.println("Pulei excluir: Nenhuma semente no banco.");
        }
    }

    /**
     * Test of buscarPorNome method, of class SementeController.
     * Testa o filtro de pesquisa por nome ou espécie.
     */
    @Test
    public void testBuscarPorNome() {
        System.out.println("buscarPorNome");
        String termoPesquisa = "Orquidea";
        SementeController instance = new SementeController();
        List<Semente> result = instance.buscarPorNome(termoPesquisa);
        assertNotNull(result);
    }

    /**
     * Test of usarSemente method, of class SementeController.
     * Testa a funcionalidade de dar baixa no estoque (subtração de quantidade).
     */
    @Test
    public void testUsarSemente() throws Exception {
        System.out.println("usarSemente");
        SementeController instance = new SementeController();
        List<Semente> lista = instance.listarSementes();
        
        if (!lista.isEmpty()) {
            Semente s = lista.get(0);
            if (s.getQuantidade() > 0) {
                instance.usarSemente(s.getId(), 1);
            }
        } else {
            System.out.println("Pulei usarSemente: Estoque vazio ou semente inexistente.");
        }
    }

    /**
     * Test of excluirPorNome method, of class SementeController.
     * Testa a exclusão buscando o registro pelo nome exato.
     */
    @Test
    public void testExcluirPorNome() throws Exception {
        System.out.println("excluirPorNome");
        SementeController instance = new SementeController();
        
        String nomeTemp = "Semente Para Deletar " + System.currentTimeMillis();
        // Adicionado 'null' no final para o parâmetro de foto
        instance.cadastrarSemente(nomeTemp, "Especie Teste", 10, LocalDate.now(), "Local", "100%", null);
        
        instance.excluirPorNome(nomeTemp);
    }
}