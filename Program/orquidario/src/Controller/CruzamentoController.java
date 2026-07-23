package Controller;

import dao.GenericDAO;
import java.time.LocalDate;
import model.Cruzamento;
import java.util.List;

/**
 * Classe responsável por gerenciar as regras de negócio e as operações de CRUD 
 * (Create, Read, Update, Delete) para a entidade Cruzamento.
 * Faz a intermediação entre a interface gráfica (View) e o acesso a dados (DAO).
 */
public class CruzamentoController {

    private GenericDAO<Cruzamento> dao;

    /**
     * Construtor padrão da classe CruzamentoController.
     * Inicializa a instância do GenericDAO configurada para a classe Cruzamento.
     */
    public CruzamentoController() {
        this.dao = new GenericDAO<>(Cruzamento.class);
    }

    /**
     * Cadastra um novo cruzamento no banco de dados.
     * Recebe os dados da planta matriz (Planta 1) e da planta doadora de pólen (Planta 2),
     * registra automaticamente a data atual como data de cadastro e salva o registro.
     *
     * @param p1Nome  Nome da planta matriz (Planta 1).
     * @param p1Esp   Espécie da planta matriz (Planta 1).
     * @param p1Viab  Viabilidade da semente/planta matriz (Planta 1).
     * @param p1Obs   Observações adicionais sobre a planta matriz (Planta 1).
     * @param p2Nome  Nome da planta doadora (Planta 2).
     * @param p2Esp   Espécie da planta doadora (Planta 2).
     * @param p2Viab  Viabilidade da semente/planta doadora (Planta 2).
     * @param p2Obs   Observações adicionais sobre a planta doadora (Planta 2).
     * @throws Exception Se ocorrer algum erro durante a operação de salvamento no banco de dados.
     */
    public void cadastrarCruzamento(String n1, String e1, String v1, String o1, 
                                    String n2, String e2, String v2, String o2,
                                    String strDataCruzamento, String strDataEnvio, String strDataRecebimento) throws Exception {
        
        // 1. Validação das plantas (Sua validação original)
        if (n1 == null || n1.trim().isEmpty() || n2 == null || n2.trim().isEmpty()) {
            throw new Exception("As duas plantas matrizes são obrigatórias.");
        }

        // 2. Validação das datas obrigatórias (A máscara do Swing vazia geralmente fica "  /  /    ")
        if (strDataCruzamento == null || strDataCruzamento.trim().length() < 10) {
            throw new Exception("A Data do Cruzamento é obrigatória.");
        }
        if (strDataEnvio == null || strDataEnvio.trim().length() < 10) {
            throw new Exception("A Data de Envio ao Laboratório é obrigatória.");
        }

        // 3. Conversão de String para LocalDate
        java.time.format.DateTimeFormatter fmt = java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy");
        java.time.LocalDate dataCruzamento = java.time.LocalDate.parse(strDataCruzamento, fmt);
        java.time.LocalDate dataEnvio = java.time.LocalDate.parse(strDataEnvio, fmt);
        
        // A data de recebimento é opcional, então só convertemos se o usuário digitou algo completo
        java.time.LocalDate dataRecebimento = null;
        if (strDataRecebimento != null && strDataRecebimento.trim().length() == 10) {
            dataRecebimento = java.time.LocalDate.parse(strDataRecebimento, fmt);
        }

        // 4. Salva no banco
        model.Cruzamento c = new model.Cruzamento();
        c.setDataCadastro(java.time.LocalDate.now());
        
        c.setPlanta1Nome(n1); c.setPlanta1Especie(e1); c.setPlanta1Viabilidade(v1); c.setPlanta1Observacao(o1);
        c.setPlanta2Nome(n2); c.setPlanta2Especie(e2); c.setPlanta2Viabilidade(v2); c.setPlanta2Observacao(o2);
        
        // Atribui as novas datas
        c.setDataCruzamento(dataCruzamento);
        c.setDataEnvioLaboratorio(dataEnvio);
        c.setDataRecebimentoLaboratorio(dataRecebimento);

        dao.salvar(c);
    }

    /**
     * Busca os cruzamentos no banco de dados utilizando um termo de pesquisa.
     * O filtro é aplicado verificando se o termo digitado está contido no ID do cruzamento,
     * no nome da planta matriz (Planta 1) ou no nome da planta doadora (Planta 2).
     *
     * @param termoPesquisa O texto digitado pelo usuário na barra de pesquisa (pode ser o ID ou o nome de uma das plantas).
     * @return Uma lista de cruzamentos filtrada pelo termo. Retorna todos os cruzamentos se o termo for nulo ou vazio.
     */
    public List<Cruzamento> buscarCruzamentos(String termoPesquisa) {
        List<Cruzamento> todos = dao.listarTodos();
        
        // Se a barra de pesquisa estiver vazia, retorna tudo
        if (termoPesquisa == null || termoPesquisa.trim().isEmpty()) {
            return todos;
        }

        String termoLowerCase = termoPesquisa.toLowerCase();
        
        return todos.stream()
                .filter(c -> 
                    (c.getId() != null && String.valueOf(c.getId()).contains(termoLowerCase)) ||
                    (c.getPlanta1Nome() != null && c.getPlanta1Nome().toLowerCase().contains(termoLowerCase)) || 
                    (c.getPlanta2Nome() != null && c.getPlanta2Nome().toLowerCase().contains(termoLowerCase))
                )
                .toList();
    }

    /**
     * Busca um cruzamento específico no banco de dados com base no seu ID.
     *
     * @param id O identificador único do cruzamento.
     * @return O objeto Cruzamento correspondente ao ID informado, ou null se não for encontrado.
     */
    public Cruzamento buscarPorId(Integer id) {
        return dao.buscarPorId(id);
    }

    /**
     * Atualiza os dados de um cruzamento existente no banco de dados.
     * Busca o registro pelo ID e substitui as informações das plantas matriz e doadora.
     *
     * @param id      O identificador único do cruzamento a ser atualizado.
     * @param p1Nome  O novo nome da planta matriz (Planta 1).
     * @param p1Esp   A nova espécie da planta matriz (Planta 1).
     * @param p1Viab  A nova viabilidade da planta matriz (Planta 1).
     * @param p1Obs   As novas observações da planta matriz (Planta 1).
     * @param p2Nome  O novo nome da planta doadora (Planta 2).
     * @param p2Esp   A nova espécie da planta doadora (Planta 2).
     * @param p2Viab  A nova viabilidade da planta doadora (Planta 2).
     * @param p2Obs   As novas observações da planta doadora (Planta 2).
     * @throws Exception Se o cruzamento não for encontrado no banco ou se houver falha na atualização.
     */
    public void atualizarCruzamento(Integer id, String p1Nome, String p1Esp, String p1Viab, String p1Obs,
                                    String p2Nome, String p2Esp, String p2Viab, String p2Obs,
                                    String strDataCruzamento, String strDataEnvio, String strDataRecebimento) throws Exception {
        Cruzamento c = dao.buscarPorId(id);
        if (c == null) throw new Exception("Cruzamento não encontrado.");

        // Conversão de String para LocalDate
        java.time.format.DateTimeFormatter fmt = java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy");
        java.time.LocalDate dataCruzamento = java.time.LocalDate.parse(strDataCruzamento, fmt);
        java.time.LocalDate dataEnvio = java.time.LocalDate.parse(strDataEnvio, fmt);

        // A data de recebimento é opcional, então só convertemos se o usuário digitou algo completo
        java.time.LocalDate dataRecebimento = null;
        if (strDataRecebimento != null && strDataRecebimento.trim().length() == 10) {
            dataRecebimento = java.time.LocalDate.parse(strDataRecebimento, fmt);
        }
        
        c.setPlanta1Nome(p1Nome); c.setPlanta1Especie(p1Esp); c.setPlanta1Viabilidade(p1Viab); c.setPlanta1Observacao(p1Obs);
        c.setPlanta2Nome(p2Nome); c.setPlanta2Especie(p2Esp); c.setPlanta2Viabilidade(p2Viab); c.setPlanta2Observacao(p2Obs);
        c.setDataCruzamento(dataCruzamento); c.setDataEnvioLaboratorio(dataEnvio); c.setDataRecebimentoLaboratorio(dataRecebimento);
        dao.atualizar(c);
    }

    /**
     * Exclui um cruzamento do banco de dados com base no seu ID.
     *
     * @param id O identificador único do cruzamento que será removido.
     * @throws Exception Se o ID fornecido for nulo ou se ocorrer um erro durante a exclusão.
     */
    public void excluirPorId(Integer id) throws Exception {
        if (id == null) {
            throw new Exception("ID inválido para exclusão.");
        }
        
        dao.deletar(id);
    }
    
    
    /**
     * Verifica se uma determinada planta está sendo utilizada em algum cruzamento.
     * * @param nomePlanta O nome da planta que deseja verificar.
     * @return true se a planta estiver em uso, false caso contrário.
     */
    public boolean verificarPlantaEmUso(String nomePlanta) {
        if (nomePlanta == null || nomePlanta.trim().isEmpty()) {
            return false;
        }
        
        // Utiliza o seu padrão de listar todos os cruzamentos
        List<model.Cruzamento> todosCruzamentos = dao.listarTodos(); // ou dao.listarTodos() se preferir usar direto
        
        if (todosCruzamentos == null) {
            return false;
        }
        
        // Verifica se o nome bate com a Planta 1 ou com a Planta 2 de qualquer cruzamento
        return todosCruzamentos.stream().anyMatch(c -> 
            nomePlanta.equalsIgnoreCase(c.getPlanta1Nome()) || 
            nomePlanta.equalsIgnoreCase(c.getPlanta2Nome())
        );
    }
}