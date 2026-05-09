/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import dao.GenericDAO;
import model.Cliente;
import java.util.List;

/**
 * Classe responsável por gerenciar as regras de negócio e as operações de CRUD 
 * (Create, Read, Update, Delete) para a entidade Cliente.
 * Faz a intermediação entre a interface gráfica (View) e o acesso a dados (DAO).
 *
 * @author ALPHA
 */
public class ClienteController {

    private GenericDAO<Cliente> dao;

    /**
     * Construtor padrão da classe ClienteController.
     * Inicializa a instância do GenericDAO configurada para a classe Cliente.
     */
    public ClienteController() {
        this.dao = new GenericDAO<>(Cliente.class);
    }

    /**
     * Cadastra um novo cliente no banco de dados.
     * Realiza validações para garantir que o nome e o CPF foram preenchidos
     * e verifica se o CPF já existe no sistema antes de salvar.
     *
     * @param nome     O nome completo do cliente.
     * @param cpf      O CPF do cliente (deve ser único no sistema).
     * @param telefone O telefone de contato do cliente.
     * @param email    O endereço de e-mail do cliente.
     * @param endereco O endereço físico do cliente.
     * @throws Exception Se os campos obrigatórios estiverem vazios ou se o CPF já estiver cadastrado.
     */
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

    /**
     * Lista todos os clientes cadastrados no banco de dados.
     *
     * @return Uma lista contendo todos os objetos Cliente.
     */
    public List<Cliente> listarClientes() {
        return dao.listarTodos();
    }

    /**
     * Busca clientes no banco de dados utilizando um termo de pesquisa.
     * O filtro é aplicado verificando se o termo digitado está contido no nome 
     * ou no CPF do cliente.
     *
     * @param termoPesquisa O texto digitado pelo usuário na barra de pesquisa.
     * @return Uma lista de clientes filtrada pelo termo. Retorna todos os clientes se o termo for nulo ou vazio.
     */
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

    /**
     * Atualiza os dados de um cliente existente no banco de dados.
     * Verifica se o cliente existe e garante que o novo CPF informado 
     * não pertença a outro cliente já cadastrado.
     *
     * @param id       O identificador único (ID) do cliente a ser atualizado.
     * @param nome     O novo nome do cliente.
     * @param cpf      O novo CPF do cliente.
     * @param telefone O novo telefone do cliente.
     * @param email    O novo e-mail do cliente.
     * @param endereco O novo endereço do cliente.
     * @throws Exception Se o cliente não for encontrado no banco ou se o novo CPF já estiver em uso por outro registro.
     */
    public void atualizarCliente(Integer id, String nome, String cpf, String telefone, String email, String endereco) throws Exception {
        Cliente cliente = dao.buscarPorId(id);
        if (cliente == null) {
            throw new Exception("Cliente não encontrado.");
        }

        // Verifica se o CPF foi alterado e se já existe no banco em outro ID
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

    /**
     * Exclui um cliente do banco de dados com base no seu ID.
     *
     * @param id O identificador único (ID) do cliente que será removido.
     * @throws Exception Se o ID fornecido for nulo ou inválido.
     */
    public void excluirCliente(Integer id) throws Exception {
        if (id == null) {
            throw new Exception("ID inválido.");
        }
        dao.deletar(id);
    }
}