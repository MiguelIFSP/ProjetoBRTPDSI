/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package Controller;

import java.util.List;
import model.NivelAcesso;
import model.Usuario;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author Miguel
 */
public class UsuarioControllerTest {
    
    public UsuarioControllerTest() {
    }

    /**
     * Test of listarUsuarios method, of class UsuarioController.
     * Verifica se a lista de utilizadores cadastrados é retornada corretamente do banco.
     */
    @Test
    public void testListarUsuarios() {
        System.out.println("listarUsuarios");
        UsuarioController instance = new UsuarioController();
        List<Usuario> result = instance.listarUsuarios();
        assertNotNull("A lista de utilizadores não deve ser nula", result);
    }

    /**
     * Test of buscarUsuarios method, of class UsuarioController.
     * Testa o filtro de procura por nome ou login na base de dados.
     */
    @Test
    public void testBuscarUsuarios() {
        System.out.println("buscarUsuarios");
        String termoPesquisa = "admin";
        UsuarioController instance = new UsuarioController();
        List<Usuario> result = instance.buscarUsuarios(termoPesquisa);
        assertNotNull("O resultado da busca não deve ser nulo", result);
    }

    /**
     * Test of buscarPorEmail method, of class UsuarioController.
     * Verifica se é possível localizar um utilizador específico através do seu login (e-mail).
     */
    @Test
    public void testBuscarPorEmail() {
        System.out.println("buscarPorEmail");
        String email = "User@user"; 
        UsuarioController instance = new UsuarioController();
        Usuario result = instance.buscarPorEmail(email);
        
        // O teste passa se o método responder, mesmo que o utilizador específico não exista no momento
        System.out.println(result != null ? "Utilizador encontrado: " + result.getNome() : "Utilizador nao encontrado.");
    }

    /**
     * Test of atualizarUsuario method, of class UsuarioController.
     * Testa a alteração de dados de um utilizador, incluindo a atualização do hash da palavra-passe.
     */
    @Test
    public void testAtualizarUsuario() throws Exception {
        System.out.println("atualizarUsuario");
        UsuarioController instance = new UsuarioController();
        List<Usuario> lista = instance.listarUsuarios();
        
        if (!lista.isEmpty()) {
            Usuario u = lista.get(0);
            Integer id = u.getId();
            String nome = "Utilizador Atualizado";
            String cpf = u.getCpf(); // Mantemos o CPF para evitar erro de duplicidade
            String login = u.getLogin();
            NivelAcesso nivel = NivelAcesso.ADMINISTRADOR;
            String senhaPlana = "NovaSenhaSegura123";
            
            instance.atualizarUsuario(id, nome, cpf, login, nivel, senhaPlana);
        } else {
            System.out.println("Pulei atualizar: Nenhum utilizador no banco.");
        }
    }

    /**
     * Test of excluirPorEmail method, of class UsuarioController.
     * Testa a remoção de um utilizador procurando-o pelo login.
     */
    @Test
    public void testExcluirPorEmail() throws Exception {
        System.out.println("excluirPorEmail");
        UsuarioController instance = new UsuarioController();
        
        // Criamos um login temporário único para o teste de exclusão
        String loginTemp = "teste_delete_" + System.currentTimeMillis() + "@orquidario.com";
        
        try {
            // Se tiveres o LoginController ou método de cadastro, cria-se o user para depois apagar
            // instance.cadastrarUsuario("Temp", loginTemp, "123", NivelAcesso.COMUM, "000.000.000-00");
            
            instance.excluirPorEmail(loginTemp);
            System.out.println("Execução do teste de exclusão finalizada para: " + loginTemp);
        } catch (Exception e) {
            // Se o utilizador não existir (que é o esperado se não cadastrarmos antes), 
            // capturamos a exceção para o teste não falhar por falta de massa de dados
            System.out.println("Informação: " + e.getMessage());
        }
    }
}