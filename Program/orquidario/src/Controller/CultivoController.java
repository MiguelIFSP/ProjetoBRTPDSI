package Controller;

import dao.GenericDAO;
import model.Cultivo;
import model.FaseCultivo;
import model.Semente;

import java.time.LocalDate;
import java.util.List;

/**
 * Classe responsável por gerenciar as regras de negócio e as operações de CRUD 
 * para a entidade Cultivo.
 * Esta classe atua em conjunto com o SementeController para gerenciar a baixa de sementes
 * no estoque toda vez que um novo lote de cultivo é iniciado no laboratório/estufa.
 */
public class CultivoController {

    private GenericDAO<Cultivo> daoCultivo;
    private SementeController sementeController; // Integração com Sementes

    /**
     * Construtor padrão da classe CultivoController.
     * Inicializa a instância do GenericDAO para Cultivo e instancia o SementeController
     * para permitir a comunicação entre o módulo de cultivos e o estoque de sementes.
     */
    public CultivoController() {
        this.daoCultivo = new GenericDAO<>(Cultivo.class);
        this.sementeController = new SementeController();
    }

    /**
     * Inicia um novo lote de cultivo no sistema.
     * Este método primeiramente dá baixa na quantidade de sementes utilizadas no estoque. 
     * Em seguida, busca a semente correspondente e cria o registro do cultivo,
     * definindo automaticamente a fase inicial como SEMEADURA.
     *
     * @param idSemente         O identificador (ID) da semente escolhida para o cultivo.
     * @param qtdSementesUsadas A quantidade de sementes que será debitada do estoque.
     * @param qtdFrascos        A quantidade de frascos que este lote de cultivo vai ocupar.
     * @param dataInicio        A data em que o cultivo foi iniciado.
     * @param observacoes       Anotações ou observações iniciais sobre o processo.
     * @throws Exception Se a quantidade de sementes no estoque for insuficiente ou se ocorrer um erro no banco de dados.
     */
    public void iniciarCultivo(Integer idSemente, Integer qtdSementesUsadas, Integer qtdFrascos, LocalDate dataInicio, String observacoes) throws Exception {
        
        // Dá baixa no estoque de sementes
        sementeController.usarSemente(idSemente, qtdSementesUsadas);

        // Busca o objeto Semente completo para vincular ao cultivo
        GenericDAO<Semente> daoSem = new GenericDAO<>(Semente.class);
        Semente sementeEscolhada = daoSem.buscarPorId(idSemente);

        // Cria e popula o novo objeto de Cultivo
        Cultivo novoCultivo = new Cultivo();
        novoCultivo.setSemente(sementeEscolhada);
        novoCultivo.setDataInicio(dataInicio);
        novoCultivo.setQtdFrascos(qtdFrascos);
        novoCultivo.setFaseAtual(FaseCultivo.SEMEADURA); // Todo cultivo nasce na semeadura
        novoCultivo.setObservacoes(observacoes);

        daoCultivo.salvar(novoCultivo);
    }

    /**
     * Lista todos os lotes de cultivo registrados no banco de dados.
     *
     * @return Uma lista contendo todos os objetos Cultivo.
     */
    public List<Cultivo> listarCultivos() {
        return daoCultivo.listarTodos();
    }

    /**
     * Atualiza a fase atual de um lote de cultivo específico.
     * Permite também adicionar novas observações referentes à transição de fase.
     *
     * @param idCultivo        O identificador (ID) do lote de cultivo que será atualizado.
     * @param novaFase         A nova fase em que o cultivo se encontra (ex: GERMINAÇÃO, DESENVOLVIMENTO).
     * @param novasObservacoes Textos ou notas adicionais sobre a mudança de fase (pode ser nulo ou vazio).
     * @throws Exception Se o ID do cultivo não for encontrado no banco de dados.
     */
    public void avancaFase(Integer idCultivo, FaseCultivo novaFase, String novasObservacoes) throws Exception {
        Cultivo cultivo = daoCultivo.buscarPorId(idCultivo);
        if (cultivo == null) {
            throw new Exception("Lote de cultivo não encontrado.");
        }

        cultivo.setFaseAtual(novaFase);
        if (novasObservacoes != null && !novasObservacoes.trim().isEmpty()) {
            cultivo.setObservacoes(novasObservacoes);
        }

        daoCultivo.atualizar(cultivo);
    }

    /**
     * Registra a perda total ou finalização trágica de um lote de cultivo.
     * Trata-se de um método facilitador que chama a função {@link #avancaFase(Integer, FaseCultivo, String)}
     * definindo o status automaticamente para PERDIDO e prefixando o motivo fornecido.
     *
     * @param idCultivo O identificador (ID) do lote de cultivo que foi perdido.
     * @param motivo    A justificativa ou causa da perda (ex: "Contaminação por fungo").
     * @throws Exception Se o cultivo não for encontrado ou ocorrer falha ao atualizar o banco.
     */
    public void registrarPerda(Integer idCultivo, String motivo) throws Exception {
        avancaFase(idCultivo, FaseCultivo.PERDIDO, "PERDA REGISTRADA: " + motivo);
    }
}