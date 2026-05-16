
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package Controller;

import java.util.List;
import model.Cliente;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author Miguel
 */
public class ClienteControllerTest {
    
    public ClienteControllerTest() {
    }

    /**
     * Test of cadastrarCliente method.
     * Tenta cadastrar um cliente único. Se rodar duas vezes com o mesmo CPF, 
     * o teste falhará conforme a regra de negócio do Controller.
     */
    @Test
    public void testCadastrarCliente() throws Exception {
        System.out.println("cadastrarCliente");
        // Use dados novos a cada teste ou limpe o banco manualmente
        String nome = "Cliente Teste";
        String cpf = "111.222.333-44"; 
        String telefone = "(17) 99999-8888";
        String email = "cliente@teste.com";
        String endereco = "Rua de Teste, 123"; 
        ClienteController instance = new ClienteController();      
        // Se o CPF já existir, o Controller lançará Exception e o JUnit marcará como falha
        instance.cadastrarCliente(nome, cpf, telefone, email, endereco);
    }

    /**
     * Test of listarClientes method.
     * Verifica se a lista retornada não é nula.
     */
    @Test
    public void testListarClientes() {
        System.out.println("listarClientes");
        ClienteController instance = new ClienteController();
        List<Cliente> result = instance.listarClientes();       
        // Verifica se o resultado não é nulo (pode estar vazio, mas não nulo)
        assertNotNull("A lista de clientes não deve ser nula", result);
    }

    /**
     * Test of buscarClientes method.
     * Testa a filtragem por termo de pesquisa.
     */
    @Test
    public void testBuscarClientes() {
        System.out.println("buscarClientes");
        String termoPesquisa = "Teste";
        ClienteController instance = new ClienteController();
        
        List<Cliente> result = instance.buscarClientes(termoPesquisa);
        
        // Verifica se a busca retorna uma lista válida
        assertNotNull(result);
    }

    /**
     * Test of atualizarCliente method.
     * Importante: Requer um ID existente no banco de dados.
     */
    @Test
    public void testAtualizarCliente() throws Exception {
        System.out.println("atualizarCliente");
        
        ClienteController instance = new ClienteController();
        List<Cliente> lista = instance.listarClientes();
        
        // Só tenta atualizar se houver ao menos um cliente no banco
        if (!lista.isEmpty()) {
            Cliente primeiro = lista.get(0);
            Integer id = primeiro.getId();
            String nome = "Nome Atualizado";
            String cpf = primeiro.getCpf();
            String telefone = "(17) 0000-0000";
            String email = "update@email.com";
            String endereco = "Novo Endereço";
            
            instance.atualizarCliente(id, nome, cpf, telefone, email, endereco);
        } else {
            System.out.println("Pulei atualizar: Nenhum cliente no banco.");
        }
    }

    /**
     * Test of excluirCliente method, of class ClienteController.
     * Verifica se o sistema consegue remover um cliente do banco de dados.
     * O teste busca o primeiro cliente da lista e solicita sua exclusão pelo ID.
     */
    /**
    @Test
    public void testExcluirCliente() throws Exception {
        System.out.println("excluirCliente");       
        ClienteController instance = new ClienteController();
        List<Cliente> lista = instance.listarClientes();
        
        // Validação preventiva: Só tenta excluir se o banco não estiver vazio
        if (!lista.isEmpty()) {
            Integer id = lista.get(0).getId();
                instance.excluirCliente(id);      
            System.out.println("Cliente com ID " + id + " excluido com sucesso.");
        } else {
            System.out.println("Pulei excluir: Nenhum cliente no banco para realizar o teste.");
        }
    }*/
}
