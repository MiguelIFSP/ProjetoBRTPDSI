package Controller;

import dao.GenericDAO;
import model.Cruzamento;
import java.util.List;

public class CruzamentoController {

    private GenericDAO<Cruzamento> dao;

    public CruzamentoController() {
        
        this.dao = new GenericDAO<>(Cruzamento.class);
    }

    
    public void cadastrarCruzamento(String p1Nome, String p1Esp, String p1Viab, String p1Obs,
                                    String p2Nome, String p2Esp, String p2Viab, String p2Obs) throws Exception {
        Cruzamento novo = new Cruzamento();
        novo.setPlanta1Nome(p1Nome);
        novo.setPlanta1Especie(p1Esp);
        novo.setPlanta1Viabilidade(p1Viab);
        novo.setPlanta1Observacao(p1Obs);

        novo.setPlanta2Nome(p2Nome);
        novo.setPlanta2Especie(p2Esp);
        novo.setPlanta2Viabilidade(p2Viab);
        novo.setPlanta2Observacao(p2Obs);
        novo.setDataCadastro(java.time.LocalDate.now());
        dao.salvar(novo);
    }

    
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

    
    public Cruzamento buscarPorId(Integer id) {
        return dao.buscarPorId(id);
    }

   
    public void atualizarCruzamento(Integer id, String p1Nome, String p1Esp, String p1Viab, String p1Obs,
                                    String p2Nome, String p2Esp, String p2Viab, String p2Obs) throws Exception {
        Cruzamento c = dao.buscarPorId(id);
        if (c == null) throw new Exception("Cruzamento não encontrado.");

        c.setPlanta1Nome(p1Nome); c.setPlanta1Especie(p1Esp); c.setPlanta1Viabilidade(p1Viab); c.setPlanta1Observacao(p1Obs);
        c.setPlanta2Nome(p2Nome); c.setPlanta2Especie(p2Esp); c.setPlanta2Viabilidade(p2Viab); c.setPlanta2Observacao(p2Obs);
        dao.atualizar(c);
    }

  
    public void excluirPorId(Integer id) throws Exception {
        if (id == null) {
            throw new Exception("ID inválido para exclusão.");
        }
        
        dao.deletar(id);
    }
}