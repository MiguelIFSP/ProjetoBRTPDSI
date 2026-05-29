/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import dao.GenericDAO;
import java.security.SecureRandom;
import model.NivelAcesso;
import model.Usuario;
import java.util.List;
import java.util.Optional;
import org.mindrot.jbcrypt.BCrypt; 
import util.EmailUtils;

/**
 * Classe responsável por gerenciar as operações de segurança e acesso do sistema.
 * Trata o cadastro de novos usuários, garantindo a unicidade de e-mails e CPFs,
 * e realiza a autenticação (login) validando as credenciais criptografadas via jBCrypt.
 */
public class LoginController {

    private GenericDAO<Usuario> dao;

    /**
     * Construtor padrão da classe LoginController.
     * Inicializa a instância do GenericDAO configurada para a entidade Usuario.
     */
    public LoginController() {
        this.dao = new GenericDAO<>(Usuario.class);
    }

    /**
     * Cadastra um novo usuário no sistema.
     * Realiza verificações de segurança para impedir a duplicidade de e-mail (login) e CPF.
     * A senha informada em texto plano é automaticamente criptografada antes de ser salva.
     *
     * @param nome       O nome completo do usuário.
     * @param login      O e-mail de acesso do usuário (deve ser único).
     * @param senhaPlana A senha em texto puro, que será processada e transformada em hash.
     * @param nivel      O nível de acesso (Administrador ou Operador) vinculado ao usuário.
     * @param cpf        O CPF do usuário (deve ser único).
     * @throws Exception Se o e-mail ou o CPF já estiverem vinculados a outro usuário no banco de dados.
     */
    public void cadastrarUsuario(String nome, String login, String senhaPlana, NivelAcesso nivel, String cpf) throws Exception {
        
        List<Usuario> usuarios = dao.listarTodos();
        
        // Verifica se o email existe
        boolean emailJaExiste = usuarios.stream().anyMatch(u -> u.getLogin().equalsIgnoreCase(login));
        if (emailJaExiste) {
            throw new Exception("Este e-mail já está cadastrado no sistema.");
        }

        // Verifica se o CPF já existe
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
    
    /**
     * Autentica o acesso de um usuário ao sistema.
     * Busca o usuário pelo e-mail (login) fornecido e, caso encontrado, compara a 
     * senha em texto plano digitada com o Hash armazenado no banco, utilizando o jBCrypt.
     *
     * @param login      O e-mail digitado pelo usuário na tela de login.
     * @param senhaPlana A senha digitada pelo usuário na tela de login.
     * @return O objeto Usuario com as informações do usuário autenticado.
     * @throws Exception Se os campos estiverem vazios, se a senha estiver incorreta ou se o usuário não existir.
     */
    public Usuario autenticar(String login, String senhaPlana) throws Exception {
        
        if (login == null || login.trim().isEmpty() || senhaPlana == null || senhaPlana.trim().isEmpty()) {
            throw new Exception("Por favor, preencha o usuário e a senha.");
        }

        // De acordo com a documentação, como o BCrypt usa Salt, cada hash gerado é único. 
        // Então precisamos primeiro achar o usuário no banco para depois testar a senha contra o hash dele.
        List<Usuario> usuarios = dao.listarTodos();
        
        Optional<Usuario> usuarioEncontrado = usuarios.stream()
                .filter(u -> u.getLogin().equalsIgnoreCase(login))
                .findFirst();
        
        // Verificação para ver se achou alguém com esse e-mail
        if (usuarioEncontrado.isPresent()) {
            Usuario usuario = usuarioEncontrado.get();
            // A função checkpw do jBCrypt pega a senha plana digitada e extrai o Salt automaticamente 
            // do hash que veio do banco para ver se está tudo batendo certinho.
            if (BCrypt.checkpw(senhaPlana, usuario.getSenhaHash())) {
                usuario.setSenhaHash(null);
                return usuario; // Senha bateu, login com sucesso
            } else {
                throw new Exception("Senha incorreta.");
            }
        } else {
            throw new Exception("Usuário não encontrado no sistema.");
        }
    }
    
    //retorna o pin enviado via e-mail ou
    //-1 caso não consiga enviar.
    public static int enviarEmail(String email){
        // 1. Instancia o gerador de números aleatórios seguro
        SecureRandom random = new SecureRandom();

        // 2. Gera um número entre 100.000 e 999.999
        // O nextInt(900000) gera de 0 a 899.999. Somando 100.000 garantimos que sempre terá 6 dígitos.
        int numeroPin = 100000 + random.nextInt(900000); 
       
        // 3. Converte o número para String
        String pin = String.valueOf(numeroPin);

        // 4. Envia o e-mail com o PIN gerado
        boolean enviado = EmailUtils.enviarEmailRecuperacao(email, pin);
        
        if(enviado){
            return numeroPin;
        }
        else{
            return -1;
        }
    }

    /**
     * Gera um Hash criptográfico altamente seguro utilizando a biblioteca jBCrypt.
     * O algoritmo cria um 'Salt' automático e o incorpora ao Hash final, protegendo
     * contra ataques de dicionário e Rainbow Tables.
     *
     * @param textoPadrao A senha em formato de texto puro (plano) que será criptografada.
     * @return Uma String contendo o Hash final seguro (com o salt embutido).
     * @throws RuntimeException Caso ocorra alguma falha durante o processo de geração do hash.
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