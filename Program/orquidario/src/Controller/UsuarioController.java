package Controller;

import dao.GenericDAO;
import model.Usuario;
import java.util.List;

public class UsuarioController {

    private GenericDAO<Usuario> dao;

    public UsuarioController() {
        this.dao = new GenericDAO<>(Usuario.class);
    }

    public List<Usuario> listarUsuarios() {
        return dao.listarTodos();
    }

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

    
    public void excluirPorEmail(String email) throws Exception {
        List<Usuario> todos = dao.listarTodos();
        Usuario usuarioParaExcluir = todos.stream()
                .filter(u -> u.getLogin().equals(email))
                .findFirst()
                .orElseThrow(() -> new Exception("Usuário não encontrado."));
        
        dao.deletar(usuarioParaExcluir.getId());
    }
    public Usuario buscarPorEmail(String email) {
        return dao.listarTodos().stream()
                .filter(u -> u.getLogin().equals(email))
                .findFirst()
                .orElse(null);
    }

    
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