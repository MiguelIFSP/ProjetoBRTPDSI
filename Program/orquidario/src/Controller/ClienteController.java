package Controller;

import dao.GenericDAO;
import model.Cliente;
import java.util.List;

/**
 * Classe responsável por gerenciar as regras de negócio e as operações
 * relacionadas à entidade Cliente.
 * Faz a ponte entre a interface gráfica de clientes e o acesso aos dados (DAO).
 */
public class ClienteController {

    private GenericDAO<Cliente> dao;

    /**
     * Construtor padrão.
     * Inicializa o GenericDAO configurado para a entidade Cliente.
     */
    public ClienteController() {
        this.dao = new GenericDAO<>(Cliente.class);
    }

    /**
     * Valida os dados obrigatórios e cadastra um novo cliente no banco.
     *
     * @param nome     Nome completo do cliente.
     * @param cpf      CPF do cliente (único).
     * @param telefone Telefone de contato.
     * @param email    Endereço de e-mail.
     * @param endereco Endereço físico.
     * @throws Exception Se os campos obrigatórios (Nome e CPF) estiverem vazios.
     */
    public void cadastrarCliente(String nome, String cpf, String telefone, String email, String endereco) throws Exception {
        if (nome == null || nome.trim().isEmpty() || cpf == null || cpf.trim().isEmpty()) {
            throw new Exception("Os campos Nome e CPF são obrigatórios.");
        }

        Cliente novoCliente = new Cliente();
        novoCliente.setNome(nome);
        novoCliente.setCpf(cpf);
        novoCliente.setTelefone(telefone);
        novoCliente.setEmail(email);
        novoCliente.setEndereco(endereco);

        dao.salvar(novoCliente);
    }

    /**
     * Retorna a lista completa de clientes cadastrados.
     *
     * @return Lista de objetos Cliente.
     */
    public List<Cliente> listarClientes() {
        return dao.listarTodos();
    }

    /**
     * Busca clientes por nome ou CPF utilizando um termo de pesquisa.
     *
     * @param termoPesquisa O texto digitado na barra de busca.
     * @return Lista de clientes que correspondem ao filtro.
     */
    public List<Cliente> buscarClientes(String termoPesquisa) {
        List<Cliente> todos = dao.listarTodos();
        
        if (termoPesquisa == null || termoPesquisa.trim().isEmpty()) {
            return todos;
        }

        String termoLowerCase = termoPesquisa.toLowerCase();
        
        return todos.stream()
                .filter(c -> c.getNome().toLowerCase().contains(termoLowerCase) || 
                             c.getCpf().contains(termoPesquisa))
                .toList(); 
    }

    /**
     * Atualiza as informações de um cliente existente.
     *
     * @param id       O identificador do cliente a ser editado.
     * @param nome     Novo nome.
     * @param cpf      Novo CPF.
     * @param telefone Novo telefone.
     * @param email    Novo e-mail.
     * @param endereco Novo endereço.
     * @throws Exception Se o cliente não for encontrado no banco.
     */
    public void atualizarCliente(Integer id, String nome, String cpf, String telefone, String email, String endereco) throws Exception {
        Cliente cliente = dao.buscarPorId(id);
        if (cliente == null) {
            throw new Exception("Cliente não encontrado no sistema.");
        }

        cliente.setNome(nome);
        cliente.setCpf(cpf);
        cliente.setTelefone(telefone);
        cliente.setEmail(email);
        cliente.setEndereco(endereco);

        dao.atualizar(cliente);
    }

    /**
     * Remove um cliente do banco de dados pelo ID.
     *
     * @param id O identificador do cliente a ser excluído.
     * @throws Exception Se o ID for inválido.
     */
    public void excluirCliente(Integer id) throws Exception {
        if (id == null) {
            throw new Exception("ID inválido para exclusão.");
        }
        dao.deletar(id);
    }
}