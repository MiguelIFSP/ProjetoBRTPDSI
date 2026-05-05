/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import dao.GenericDAO;
import model.NivelAcesso;
import model.Usuario;
import java.util.List;
import java.util.Optional;
import org.mindrot.jbcrypt.BCrypt; 

public class LoginController {

    private GenericDAO<Usuario> dao;

    public LoginController() {
        this.dao = new GenericDAO<>(Usuario.class);
    }

    
   public void cadastrarUsuario(String nome, String login, String senhaPlana, NivelAcesso nivel, String cpf) throws Exception {
        
        List<Usuario> usuarios = dao.listarTodos();
        
        // aqui é pra verificar se o email existe
        boolean emailJaExiste = usuarios.stream().anyMatch(u -> u.getLogin().equalsIgnoreCase(login));
        if (emailJaExiste) {
            throw new Exception("Este e-mail já está cadastrado no sistema.");
        }

        // verifica se o CPF já existe
        boolean cpfJaExiste = usuarios.stream().anyMatch(u -> u.getCpf().equals(cpf));
        if (cpfJaExiste) {
            throw new Exception("Este CPF já está cadastrado no sistema.");
        }

        Usuario novoUsuario = new Usuario();
        novoUsuario.setNome(nome);
        novoUsuario.setLogin(login);
        novoUsuario.setCpf(cpf); 
        novoUsuario.setSenhaHash(gerarHashSeguro(senhaPlana)); 
        novoUsuario.setNivelAcesso(nivel);

        dao.salvar(novoUsuario);
    }
    
    
    public Usuario autenticar(String login, String senhaPlana) throws Exception {
        
       
        if (login == null || login.trim().isEmpty() || senhaPlana == null || senhaPlana.trim().isEmpty()) {
            throw new Exception("Por favor, preencha o usuário e a senha.");
        }

        // de acordo com a documentação, como o BCrypt usa Salt, cada hash gerado é único. 
        // então precisamos primeiro achar o usuário no banco para depois testar a senha contra o hash dele.

        // aqui então busca todos os usuários e filtra pelo e-mail digitado (vamos mudar pra buscar de outra maneira)
        List<Usuario> usuarios = dao.listarTodos();
        
        Optional<Usuario> usuarioEncontrado = usuarios.stream()
                .filter(u -> u.getLogin().equalsIgnoreCase(login))
                .findFirst();

        // verificação pra ver se achou alguém com esse e-mail
        if (usuarioEncontrado.isPresent()) {
            Usuario usuario = usuarioEncontrado.get();
            
            //a função checkpw do jBCrypt pega a senha plana digitada e extrai o Salt automaticamente .
            // do hash que veio do banco para ver se ta tudo batendo certin.
            if (BCrypt.checkpw(senhaPlana, usuario.getSenhaHash())) {
                return usuario; // Senha bateu, login com sucesso
            } else {
                throw new Exception("Senha incorreta.");
            }
        } else {
            throw new Exception("Usuário não encontrado no sistema.");
        }
    }

    
    /**
     * Método atualizado que usa o jBCrypt para gerar o Hash com Salt automático.
     */
    public String gerarHashSeguro(String textoPadrao) {
        try {
            // O BCrypt.gensalt() gera o salt aleatório para a senha.
            // O padrão é de custo 10 (log_rounds), o que já é bem seguro e rápido.
            // O método hashpw junta a senha limpa com o salt gerado e devolve o hash final.
            return BCrypt.hashpw(textoPadrao, BCrypt.gensalt());
            
        } catch (Exception ex) {
            throw new RuntimeException("Erro ao gerar criptografia da senha pelo BCrypt.", ex);
        }
    }
}