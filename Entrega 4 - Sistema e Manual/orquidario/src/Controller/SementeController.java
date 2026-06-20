package Controller;

import dao.GenericDAO;
import model.Semente;

import java.time.LocalDate;
import java.util.List;

/**
 * Classe responsável por gerenciar as regras de negócio e as operações de CRUD 
 * para a entidade Semente.
 * Controla o estoque de sementes, cadastros, edições e fornece métodos integrados
 * para a baixa de estoque quando as sementes são utilizadas em cultivos.
 */
public class SementeController {

    private GenericDAO<Semente> dao;

    /**
     * Construtor padrão da classe SementeController.
     * Inicializa a instância do GenericDAO configurada para a entidade Semente.
     */
    public SementeController() {
        this.dao = new GenericDAO<>(Semente.class);
    }

    /**
     * Cadastra uma nova semente no banco de dados.
     * Realiza validações para garantir que os campos obrigatórios (Nome e Espécie)
     * sejam preenchidos e que a quantidade inicial não seja um valor negativo.
     *
     * @param nome        O nome popular ou de identificação da semente.
     * @param especie     A espécie botânica da semente.
     * @param quantidade  A quantidade inicial de sementes dando entrada no estoque.
     * @param dataColeta  A data em que a semente foi coletada.
     * @param origem      A origem ou fornecedor da semente.
     * @param viabilidade O status de viabilidade da semente (ex: Alta, Média, Baixa).
     * @throws Exception Se os campos obrigatórios estiverem vazios ou se a quantidade for negativa.
     */
    public void cadastrarSemente(String nome, String especie, Integer quantidade, LocalDate dataColeta, String origem, String viabilidade, byte[] foto) throws Exception {
        if (nome == null || nome.trim().isEmpty() || especie == null || especie.trim().isEmpty()) {
            throw new Exception("Os campos Nome e Espécie são obrigatórios.");
        }
        if (quantidade == null || quantidade < 0) {
            throw new Exception("A quantidade não pode ser negativa.");
        }

        Semente novaSemente = new Semente();
        novaSemente.setNome(nome);
        novaSemente.setEspecie(especie);
        novaSemente.setQuantidade(quantidade);
        novaSemente.setDataColeta(dataColeta);
        novaSemente.setOrigem(origem);
        novaSemente.setViabilidade(viabilidade);
        novaSemente.setFoto(foto);

        dao.salvar(novaSemente);
    }

    /**
     * Lista todas as sementes cadastradas no estoque.
     *
     * @return Uma lista contendo todos os objetos Semente.
     */
    public List<Semente> listarSementes() {
        return dao.listarTodos();
    }

    /**
     * Atualiza os dados de um registro de semente já existente no banco de dados.
     *
     * @param id          O identificador único da semente a ser editada.
     * @param nome        O novo nome da semente.
     * @param especie     A nova espécie botânica.
     * @param quantidade  A nova quantidade em estoque.
     * @param dataColeta  A nova data de coleta.
     * @param origem      A nova origem.
     * @param viabilidade O novo status de viabilidade.
     * @throws Exception Se o ID informado não for encontrado no banco de dados.
     */
    public void atualizarSemente(Integer id, String nome, String especie, Integer quantidade, java.time.LocalDate dataColeta, String origem, String viabilidade, byte[] foto) throws Exception {
        model.Semente semente = dao.buscarPorId(id);
        if (semente == null) {
            throw new Exception("Semente não encontrada no sistema.");
        }

        semente.setNome(nome);
        semente.setEspecie(especie);
        semente.setQuantidade(quantidade);
        semente.setDataColeta(dataColeta);
        semente.setOrigem(origem);
        semente.setViabilidade(viabilidade);
        
        // Se o usuário selecionou uma imagem nova na tela de edição, nós atualizamos.
        // Se a "imagemSelecionada" vier nula, significa que ele não mexeu na foto, então mantemos a que já estava no banco!
        if (foto != null) {
            semente.setFoto(foto);
        }

        dao.atualizar(semente);
    }

    /**
     * Exclui um registro de semente do banco de dados utilizando o seu ID numérico.
     *
     * @param id O identificador único da semente que será removida.
     * @throws Exception Se o ID for nulo.
     */
    public void excluirSemente(Integer id) throws Exception {
        if (id == null) {
            throw new Exception("ID inválido.");
        }
        dao.deletar(id);
    }
    
    /**
     * Busca sementes no estoque utilizando um termo de pesquisa.
     * O filtro varre os registros e retorna correspondências parciais ou totais 
     * no Nome ou na Espécie, ignorando letras maiúsculas e minúsculas.
     *
     * @param termoPesquisa O texto digitado na barra de pesquisa.
     * @return Uma lista de sementes que correspondem ao filtro, ou todas se o termo for vazio.
     */
    public List<Semente> buscarPorNome(String termoPesquisa) {
        List<Semente> todasSementes = dao.listarTodos();
        
        // Se a pessoa não digitou nada, devolve a lista inteira
        if (termoPesquisa == null || termoPesquisa.trim().isEmpty()) {
            return todasSementes;
        }

        // Filtra usando Streams do Java (compara ignorando maiúsculas/minúsculas)
        String termoLowerCase = termoPesquisa.toLowerCase();
        
        return todasSementes.stream()
                .filter(s -> s.getNome().toLowerCase().contains(termoLowerCase) || 
                             s.getEspecie().toLowerCase().contains(termoLowerCase))
                .toList(); // Se o seu Java for mais antigo (pré-16), troque por .collect(Collectors.toList());
    }
    
    /**
     * Realiza a baixa no estoque de uma semente quando ela é utilizada para iniciar um cultivo.
     * Faz validações críticas para garantir que a quantidade não fique negativa (estoque insuficiente)
     * e que o valor debitado seja válido.
     *
     * @param id              O identificador único da semente que será utilizada.
     * @param quantidadeUsada A quantidade de sementes que será subtraída do estoque atual.
     * @throws Exception Se a quantidade a ser usada for inválida, se a semente não for encontrada 
     * ou se a quantidade desejada for maior que o saldo em estoque.
     */
    public void usarSemente(Integer id, Integer quantidadeUsada) throws Exception {
        if (quantidadeUsada == null || quantidadeUsada <= 0) {
            throw new Exception("A quantidade a ser usada deve ser maior que zero.");
        }

        Semente semente = dao.buscarPorId(id);
        
        if (semente == null) {
            throw new Exception("Semente não encontrada no sistema.");
        }

        // Não deixa o estoque ficar negativo
        if (semente.getQuantidade() < quantidadeUsada) {
            throw new Exception("Estoque insuficiente! Você tem " + semente.getQuantidade() + 
                                " sementes, mas tentou usar " + quantidadeUsada + ".");
        }

        // Subtrai a quantidade e salva no banco
        semente.setQuantidade(semente.getQuantidade() - quantidadeUsada);
        dao.atualizar(semente);
    }
    
    /**
     * Exclui um registro de semente buscando estritamente pelo nome exato.
     *
     * @param nome O nome exato da semente a ser removida.
     * @throws Exception Se nenhuma semente com o nome informado for encontrada no sistema.
     */
    public void excluirPorNome(String nome) throws Exception {
        List<Semente> todas = dao.listarTodos();
        Semente sementeParaExcluir = todas.stream()
                .filter(s -> s.getNome().equals(nome))
                .findFirst()
                .orElseThrow(() -> new Exception("Semente não encontrada."));
        
        dao.deletar(sementeParaExcluir.getId());
    }
}