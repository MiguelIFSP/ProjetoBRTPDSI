/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import dao.GenericDAO;
import model.Plantas;
import java.time.LocalDate;
import java.util.List;
/**
 *
 * @author Alpha
 */
/**
 * Controlador responsável por gerenciar as regras de negócio da entidade Planta.
 * Faz a intermediação entre as telas de gestão de plantas e o acesso ao banco de dados.
 */
public class PlantasController {

    private GenericDAO<Plantas> dao;

    /**
     * Construtor padrão que inicializa o DAO genérico para a classe Planta.
     */
    public PlantasController() {
        this.dao = new GenericDAO<>(Plantas.class);
    }

    /**
     * Cadastra uma nova planta no estoque do orquidário.
     *
     * @param nome                   Nome comum ou comercial da planta.
     * @param especie                Espécie botânica.
     * @param dataAquisicaoPlantio   Data em que a planta entrou no estoque ou foi plantada.
     * @param origem                 De onde a planta veio (Fornecedor, Estufa, Cruzamento).
     * @param estagioDesenvolvimento Estágio atual (Ex: Muda, Jovem, Adulta).
     * @param statusSaude            Condição fitossanitária (Ex: Saudável, Praga).
     * @param foto                   Vetor de bytes contendo a imagem da planta (pode ser null).
     * @throws Exception Se os campos obrigatórios estiverem ausentes.
     */
    public void cadastrarPlanta(String nome, String especie, LocalDate dataAquisicaoPlantio, 
                                String origem, String estagioDesenvolvimento, String statusSaude, byte[] foto) throws Exception {
        
        if (nome == null || nome.trim().isEmpty() || especie == null || especie.trim().isEmpty()) {
            throw new Exception("Os campos Nome e Espécie são obrigatórios.");
        }
        if (dataAquisicaoPlantio == null) {
            throw new Exception("A data de aquisição/plantio é obrigatória.");
        }

        Plantas novaPlanta = new Plantas();
        novaPlanta.setNome(nome);
        novaPlanta.setEspecie(especie);
        novaPlanta.setDataAquisicaoPlantio(dataAquisicaoPlantio);
        novaPlanta.setOrigem(origem);
        novaPlanta.setEstagioDesenvolvimento(estagioDesenvolvimento);
        novaPlanta.setStatusSaude(statusSaude);
        novaPlanta.setFoto(foto);

        dao.salvar(novaPlanta);
    }

    /**
     * Retorna a lista de todas as plantas cadastradas no banco de dados.
     *
     * @return Lista de objetos Planta.
     */
    public List<Plantas> listarPlantas() {
        return dao.listarTodos();
    }

    /**
     * Busca plantas utilizando um termo de pesquisa (filtra por nome ou espécie).
     *
     * @param termo O texto digitado na barra de pesquisa.
     * @return Lista de plantas filtradas.
     */
    public List<Plantas> buscarPlantas(String termo) {
        List<Plantas> todas = dao.listarTodos();
        
        if (termo == null || termo.trim().isEmpty()) {
            return todas;
        }

        String termoLowerCase = termo.toLowerCase();
        
        return todas.stream()
                .filter(p -> p.getNome().toLowerCase().contains(termoLowerCase) || 
                             p.getEspecie().toLowerCase().contains(termoLowerCase))
                .toList();
    }

    /**
     * Atualiza as informações de uma planta já existente no sistema.
     *
     * @param id O identificador único da planta.
     * @throws Exception Se a planta não for encontrada no banco.
     */
    public void atualizarPlanta(Integer id, String nome, String especie, LocalDate dataAquisicaoPlantio, 
                                String origem, String estagioDesenvolvimento, String statusSaude, byte[] foto) throws Exception {
        
        Plantas planta = dao.buscarPorId(id);
        if (planta == null) {
            throw new Exception("Planta não encontrada no sistema.");
        }

        if (nome == null || nome.trim().isEmpty() || especie == null || especie.trim().isEmpty()) {
            throw new Exception("Os campos Nome e Espécie são obrigatórios.");
        }

        planta.setNome(nome);
        planta.setEspecie(especie);
        planta.setDataAquisicaoPlantio(dataAquisicaoPlantio);
        planta.setOrigem(origem);
        planta.setEstagioDesenvolvimento(estagioDesenvolvimento);
        planta.setStatusSaude(statusSaude);
        
        // Só atualiza a foto se uma nova imagem for enviada
        if (foto != null) {
            planta.setFoto(foto);
        }

        dao.atualizar(planta);
    }

    /**
     * Exclui uma planta do banco de dados pelo seu ID.
     *
     * @param id O identificador da planta.
     * @throws Exception Se o ID for nulo ou inválido.
     */
    public void excluirPlanta(Integer id) throws Exception {
        if (id == null) {
            throw new Exception("ID inválido para exclusão.");
        }
        dao.deletar(id);
    }
}