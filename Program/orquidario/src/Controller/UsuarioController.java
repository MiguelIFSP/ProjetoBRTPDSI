package Controller;

import dao.GenericDAO;
import model.Usuario;
import java.util.List;

/**
 * Classe responsável por gerenciar as regras de negócio e as operações
 * relacionadas à entidade Usuario.
 * Faz a ponte entre a interface gráfica e o acesso aos dados (DAO), 
 * lidando com listagens, exclusões e atualizações de perfil.
 */
public class UsuarioController {

    private GenericDAO<Usuario> dao;

    /**
     * Construtor padrão da classe UsuarioController.
     * Inicializa a instância do GenericDAO configurada para a entidade Usuario.
     */
    public UsuarioController() {
        this.dao = new GenericDAO<>(Usuario.class);
    }

    /**
     * Lista todos os usuários cadastrados no banco de dados.
     *
     * @return Uma lista contendo todos os objetos Usuario.
     */
    public List<Usuario> listarUsuarios() {
        return dao.listarTodos();
    }

    /**
     * Busca usuários no banco de dados com base em um termo de pesquisa.
     * O filtro verifica se o termo digitado está contido no Nome ou no Login (e-mail)
     * do usuário, ignorando letras maiúsculas e minúsculas.
     *
     * @param termoPesquisa O texto digitado pelo usuário na barra de pesquisa.
     * @return Uma lista de usuários que correspondem ao filtro, ou todos os usuários caso o termo seja nulo/vazio.
     */
    public List<Usuario> buscarUsuarios(String termoPesquisa) {
        List<Usuario> todos = dao.listarTodos();
        if (termoPesquisa == null || termoPesquisa.trim().isEmpty()) {
            return todos;
        }

        String termoLowerCase = termoPesquisa.toLowerCase();
        return todos.stream()
                .filter(u -> u.getNome().toLowerCase().contains(termoLowerCase) || 
                             u.getLogin().toLowerCase().contains(termoLowerCase))
                .toList(); 
    }

    /**
     * Exclui um usuário do banco de dados utilizando o seu e-mail (login) como referência.
     *
     * @param email O e-mail exato do usuário que deverá ser excluído.
     * @throws Exception Se nenhum usuário com o e-mail informado for encontrado no sistema.
     */
    public void excluirPorEmail(String email) throws Exception {
        List<Usuario> todos = dao.listarTodos();
        Usuario usuarioParaExcluir = todos.stream()
                .filter(u -> u.getLogin().equals(email))
                .findFirst()
                .orElseThrow(() -> new Exception("Usuário não encontrado."));
        
        dao.deletar(usuarioParaExcluir.getId());
    }

    /**
     * Busca as informações detalhadas de um único usuário através do seu e-mail (login).
     *
     * @param email O e-mail (login) exato a ser buscado.
     * @return O objeto Usuario correspondente ao e-mail, ou null caso não seja encontrado.
     */
    public Usuario buscarPorEmail(String email) {
        return dao.listarTodos().stream()
                .filter(u -> u.getLogin().equals(email))
                .findFirst()
                .orElse(null);
    }

    /**
     * Atualiza os dados de perfil e acesso de um usuário existente.
     * Caso o campo de senha seja preenchido com uma senha nova (diferente do placeholder padrão da interface),
     * uma nova criptografia (Hash) será gerada antes de salvar no banco.
     *
     * @param id         O identificador único do usuário a ser atualizado.
     * @param nome       O novo nome do usuário.
     * @param cpf        O novo CPF do usuário.
     * @param login      O novo e-mail (login) de acesso.
     * @param nivel      O novo nível de acesso (Administrador ou Operador).
     * @param senhaPlana A senha digitada no formulário. Se vazia ou igual ao placeholder padrão, a senha atual é mantida.
     * @throws Exception Se o usuário não for encontrado pelo ID no banco de dados.
     */
    public void atualizarUsuario(Integer id, String nome, String cpf, String login, model.NivelAcesso nivel, String senhaPlana) throws Exception {
        Usuario u = dao.buscarPorId(id);
        if (u == null) {
            throw new Exception("Usuário não encontrado no banco de dados.");
        }

        u.setNome(nome);
        u.setCpf(cpf);
        u.setLogin(login);
        u.setNivelAcesso(nivel);

        // Se ele digitou uma senha nova (diferente do placeholder padrão), nós criptografamos e atualizamos.
        // Se ele deixou em branco ou com o placeholder, a senha antiga é mantida no banco.
        if (senhaPlana != null && !senhaPlana.trim().isEmpty() && !senhaPlana.equals("0123456789012345")) {
            Controller.LoginController loginController = new Controller.LoginController();
            u.setSenhaHash(loginController.gerarHashSeguro(senhaPlana));
        }

        dao.atualizar(u);
    }
}