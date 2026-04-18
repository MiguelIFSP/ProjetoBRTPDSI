/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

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
        
        
        if (nome == null || nome.trim().isEmpty()) {
            throw new Exception("Erro: O campo 'Nome' é obrigatório.");
        }
        if (especie == null || especie.trim().isEmpty()) {
            throw new Exception("Erro: O campo 'Espécie' é obrigatório.");
        }
        if (quantidade == null || quantidade < 0) {
            throw new Exception("Erro: A quantidade não pode ser negativa.");
        }

        
        Semente semente = new Semente();
        semente.setNome(nome);
        semente.setEspecie(especie);
        semente.setQuantidade(quantidade);
        semente.setDataColeta(dataColeta);
        semente.setOrigem(origem);
        semente.setViabilidade(viabilidade);

        // isso aqui é pra mandar pro banco mas nao testei ainda entao nao mexe
        dao.salvar(semente);
    }


    public List<Semente> listarSementes() {
        return dao.listarTodos();
    }

    public void atualizarSemente(Integer id, String nome, String especie, Integer quantidade, LocalDate dataColeta, String origem, String viabilidade) throws Exception {
        
        // aqui é pra buscar semente no banco, mas nao testei ainda também
        Semente semente = dao.buscarPorId(id);
        
        if (semente == null) {
            throw new Exception("Erro: Semente não encontrada no banco de dados.");
        }

        // daqui pra baixo é pra atualizar os trem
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
            throw new Exception("Erro: ID inválido para exclusão.");
        }
        dao.deletar(id);
    }
}