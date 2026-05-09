/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package testes;
import Controller.LoginController;
import model.NivelAcesso;
import model.Usuario;

public class TesteBanco {

    public static void main(String[] args) {
        
        System.out.println("Iniciando conexão com o banco de dados...");
        LoginController controller = new LoginController();
        
        // ==========================================
        // TESTE 1: CADASTRAR UM USUARIO ADM
        // ==========================================
        System.out.println("\n--- TESTE 1: CADASTRO ---");
        try {
            // Tenta cadastrar um usuario ADM
// Substitua a linha a\ ntiga por esta aqui:
controller.cadastrarUsuario("gustavo", "gustavo@orquidario.com", "senhaSegura123", NivelAcesso.ADMINISTRADOR, "111.222.333-44");            System.out.println("SUCESSO: Usuário cadastrado no banco de dados!");
        } catch (Exception e) {
            System.out.println("ERRO AO CADASTRAR: " + e.getMessage());
        }

        // ==========================================
        // TESTE 2: TENTANDO LOGAR COM O USUARIO CRIADO
        // ==========================================
        System.out.println("\n--- TESTE 2: LOGIN CORRETO ---");
        try {
            Usuario logado = controller.autenticar("gustavo@orquidario.com", "senhaSegura123");
            System.out.println("SUCESSO: Login efetuado! Bem-vindo(a), " + logado.getNome());
            System.out.println("Nível de acesso do usuário: " + logado.getNivelAcesso());
        } catch (Exception e) {
            System.out.println("ERRO NO LOGIN: " + e.getMessage());
        }

        // ==========================================
        // TESTE 3: VENDO CASO DE ERRO
        // ==========================================
        System.out.println("\n--- TESTE 3: LOGIN COM SENHA ERRADA ---");
        try {
            Usuario hacker = controller.autenticar("gustavo@orquidario.com", "senhaErrada");
            System.out.println("SUCESSO: Login efetuado!");
        } catch (Exception e) {
            System.out.println("ERRO NO LOGIN (deu certo): " + e.getMessage());
        }
        
        
        System.exit(0);
    }
}