package Controller;

import dao.GenericDAO;
import model.Semente;

import java.time.LocalDate;
import java.util.List;

public class SementeController {

    private GenericDAO<Semente> dao;

    public SementeController() {
        this.dao = new GenericDAO<>(Semente.class);
    }

    
    public void cadastrarSemente(String nome, String especie, Integer quantidade, LocalDate dataColeta, String origem, String viabilidade) throws Exception {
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

        dao.salvar(novaSemente);
    }

    
    public List<Semente> listarSementes() {
        return dao.listarTodos();
    }

    // --- ATUALIZAR (Editar) ---
    public void atualizarSemente(Integer id, String nome, String especie, Integer quantidade, LocalDate dataColeta, String origem, String viabilidade) throws Exception {
        Semente semente = dao.buscarPorId(id);
        if (semente == null) {
            throw new Exception("Semente não encontrada no sistema.");
        }

        semente.setNome(nome);
        semente.setEspecie(especie);
        semente.setQuantidade(quantidade);
        semente.setDataColeta(dataColeta);
        semente.setOrigem(origem);
        semente.setViabilidade(viabilidade);

        dao.atualizar(semente);
    }

    
    public void excluirSemente(Integer id) throws Exception {
        if (id == null) {
            throw new Exception("ID inválido.");
        }
        dao.deletar(id);
    }
    
    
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
     * aq é pra dar baixa no estoque de uma semente quando ela for plantada no laboratório.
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
    
    public void excluirPorNome(String nome) throws Exception {
        List<Semente> todas = dao.listarTodos();
        Semente sementeParaExcluir = todas.stream()
                .filter(s -> s.getNome().equals(nome))
                .findFirst()
                .orElseThrow(() -> new Exception("Semente não encontrada."));
        
        dao.deletar(sementeParaExcluir.getId());
    }
}