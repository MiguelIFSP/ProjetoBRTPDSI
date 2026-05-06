/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

/**
 *
 * @author ALPHA
 */
import dao.GenericDAO;
import model.Cliente;
import java.util.List;

public class ClienteController {

    private GenericDAO<Cliente> dao;

    public ClienteController() {
        this.dao = new GenericDAO<>(Cliente.class);
    }

    // --- CADASTRAR ---
    public void cadastrarCliente(String nome, String cpf, String telefone, String email, String endereco) throws Exception {
        if (nome == null || nome.trim().isEmpty()) {
            throw new Exception("O nome do cliente é obrigatório.");
        }
        if (cpf == null || cpf.trim().isEmpty()) {
            throw new Exception("O CPF do cliente é obrigatório.");
        }

        // Verificar se o CPF já existe no banco
        List<Cliente> clientes = dao.listarTodos();
        boolean cpfJaExiste = clientes.stream().anyMatch(c -> c.getCpf().equals(cpf));
        
        if (cpfJaExiste) {
            throw new Exception("Este CPF já está cadastrado para outro cliente.");
        }

        Cliente novoCliente = new Cliente();
        novoCliente.setNome(nome);
        novoCliente.setCpf(cpf);
        novoCliente.setTelefone(telefone);
        novoCliente.setEmail(email);
        novoCliente.setEndereco(endereco);

        dao.salvar(novoCliente);
    }

    // --- LISTAR TODOS ---
    public List<Cliente> listarClientes() {
        return dao.listarTodos();
    }

    // --- BUSCAR POR NOME OU CPF (para se tiver uma barra de pesquisa) ---
    public List<Cliente> buscarClientes(String termoPesquisa) {
        List<Cliente> todos = dao.listarTodos();
        
        if (termoPesquisa == null || termoPesquisa.trim().isEmpty()) {
            return todos;
        }

        String termoLowerCase = termoPesquisa.toLowerCase();
        
        return todos.stream()
                .filter(c -> c.getNome().toLowerCase().contains(termoLowerCase) || 
                             (c.getCpf() != null && c.getCpf().contains(termoPesquisa)))
                .toList(); 
    }

    // --- ATUALIZAR ---
    public void atualizarCliente(Integer id, String nome, String cpf, String telefone, String email, String endereco) throws Exception {
        Cliente cliente = dao.buscarPorId(id);
        if (cliente == null) {
            throw new Exception("Cliente não encontrado.");
        }


        if (!cliente.getCpf().equals(cpf)) {
            List<Cliente> clientes = dao.listarTodos();
            boolean cpfJaExiste = clientes.stream().anyMatch(c -> c.getCpf().equals(cpf) && !c.getId().equals(id));
            if (cpfJaExiste) {
                throw new Exception("Este CPF já está sendo usado por outro cliente.");
            }
        }

        cliente.setNome(nome);
        cliente.setCpf(cpf);
        cliente.setTelefone(telefone);
        cliente.setEmail(email);
        cliente.setEndereco(endereco);

        dao.atualizar(cliente);
    }

    // --- EXCLUIR ---
    public void excluirCliente(Integer id) throws Exception {
        if (id == null) {
            throw new Exception("ID inválido.");
        }
        dao.deletar(id);
    }
}
