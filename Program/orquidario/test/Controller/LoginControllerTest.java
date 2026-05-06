/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package Controller;

import model.NivelAcesso;
import model.Usuario;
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
public class LoginControllerTest {
    
    public LoginControllerTest() {
    }
    
    @BeforeClass
    public static void setUpClass() {
    }
    
    @AfterClass
    public static void tearDownClass() {
    }
    
    @Before
    public void setUp() {
    }
    
    @After
    public void tearDown() {
    }

    /**
     * Test of cadastrarUsuario method, of class LoginController.
     * Realiza o cadastro do usuário no banco de dados após validar se o login e o CPF são únicos
     */
    @Test
    public void testCadastrarUsuario() throws Exception {
        System.out.println("cadastrarUsuario");
        String nome = "User2";
        String login = "User2@user2";
        String senhaPlana = "User2";
        NivelAcesso nivel = NivelAcesso.ADMINISTRADOR;;
        String cpf = "222.222.222-00";
        LoginController instance = new LoginController();
        instance.cadastrarUsuario(nome, login, senhaPlana, nivel, cpf);
    }

    /**
     * Verifica se o sistema identifica corretamente um usuário cadastrado, comparando as credenciais 
     * fornecidas com os dados protegidos no banco de dados para autorizar o acesso.
     */
    @Test
    public void testAutenticar() throws Exception {
        System.out.println("autenticar");
        String login = "User2@user2";
        String senhaPlana = "User2";
        LoginController instance = new LoginController();
        Usuario result = instance.autenticar(login, senhaPlana);
        assertNotNull(result);
    }

    /**
     * Test of gerarHashSeguro method, of class LoginController.
     * Gera um hash criptográfico para a senha fornecida utilizando a biblioteca 
     * jBCrypt com a aplicação automática de um salt aleatório.
     */
    @Test
    public void testGerarHashSeguro() {
        System.out.println("gerarHashSeguro");
        String textoPadrao = "User2";
        LoginController instance = new LoginController();
        String result = instance.gerarHashSeguro(textoPadrao);
        assertNotNull(result);
        assertFalse(result.isEmpty());
    }
    
}
