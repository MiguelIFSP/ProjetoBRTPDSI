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
}