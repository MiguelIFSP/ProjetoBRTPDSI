package Controller;

import dao.GenericDAO;
import model.Cultivo;
import model.FaseCultivo;
import model.Semente;

import java.time.LocalDate;
import java.util.List;

public class CultivoController {

    private GenericDAO<Cultivo> daoCultivo;
    private SementeController sementeController; // Integração com Sementes

    public CultivoController() {
        this.daoCultivo = new GenericDAO<>(Cultivo.class);
        this.sementeController = new SementeController();
    }

    
    public void iniciarCultivo(Integer idSemente, Integer qtdSementesUsadas, Integer qtdFrascos, LocalDate dataInicio, String observacoes) throws Exception {
        
        sementeController.usarSemente(idSemente, qtdSementesUsadas);

        
        GenericDAO<Semente> daoSem = new GenericDAO<>(Semente.class);
        Semente sementeEscolhada = daoSem.buscarPorId(idSemente);

       
        Cultivo novoCultivo = new Cultivo();
        novoCultivo.setSemente(sementeEscolhada);
        novoCultivo.setDataInicio(dataInicio);
        novoCultivo.setQtdFrascos(qtdFrascos);
        novoCultivo.setFaseAtual(FaseCultivo.SEMEADURA); // Todo cultivo nasce na semeadura
        novoCultivo.setObservacoes(observacoes);

        
        daoCultivo.salvar(novoCultivo);
    }

    
    public List<Cultivo> listarCultivos() {
        return daoCultivo.listarTodos();
    }

    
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

    
    public void registrarPerda(Integer idCultivo, String motivo) throws Exception {
        avancaFase(idCultivo, FaseCultivo.PERDIDO, "PERDA REGISTRADA: " + motivo);
    }
}