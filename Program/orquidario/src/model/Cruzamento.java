/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import javax.persistence.*;

/**
 * Classe de entidade que representa um Cruzamento botânico no sistema do Orquidário.
 * É mapeada para a tabela "cruzamentos" no banco de dados.
 * * Um cruzamento envolve sempre duas plantas: 
 * A Planta 1 atua como a Matriz (aquela que recebe o pólen e gera a cápsula de sementes).
 * A Planta 2 atua como a Doadora (aquela que fornece o pólen).
 * * @author ALPHA
 */
@Entity
@Table(name = "cruzamentos")
public class Cruzamento {

    /**
     * Identificador único do cruzamento no banco de dados (Chave Primária).
     * Gerado automaticamente pelo banco de dados.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    /**
     * Data em que o cruzamento foi registrado no sistema.
     */
    @Column(name = "data_cadastro")
    private java.time.LocalDate dataCadastro;

    // ==========================================
    // DADOS DA PLANTA 1 (MATRIZ / RECEPTORA)
    // ==========================================
    
    /** Nome popular ou de identificação da planta matriz. */
    @Column(length = 100) 
    private String planta1Nome;
    
    /** Espécie botânica da planta matriz. */
    @Column(length = 100) 
    private String planta1Especie;
    
    /** Status de viabilidade genética ou de saúde da planta matriz. */
    @Column(length = 20)  
    private String planta1Viabilidade;
    
    /** Local físico ou laboratório onde a planta matriz está cultivada. */
    @Column(length = 100) 
    private String planta1Local;
    
    /** Observações, notas ou histórico relevante sobre a planta matriz. */
    @Column(length = 255) 
    private String planta1Observacao;

    // ==========================================
    // DADOS DA PLANTA 2 (DOADORA DE PÓLEN)
    // ==========================================
    
    /** Nome popular ou de identificação da planta doadora de pólen. */
    @Column(length = 100) 
    private String planta2Nome;
    
    /** Espécie botânica da planta doadora de pólen. */
    @Column(length = 100) 
    private String planta2Especie;
    
    /** Status de viabilidade genética ou de saúde da planta doadora. */
    @Column(length = 20)  
    private String planta2Viabilidade;
    
    /** Local físico ou laboratório onde a planta doadora está cultivada. */
    @Column(length = 100) 
    private String planta2Local;
    
    /** Observações, notas ou histórico relevante sobre a planta doadora. */
    @Column(length = 255) 
    private String planta2Observacao;
    
    // ==========================================
    // DATAS DO PROCESSO
    // ==========================================
    
    /** Data exata em que o cruzamento foi realizado manualmente. */
    @Column(name = "data_cruzamento", nullable = false)
    private java.time.LocalDate dataCruzamento;

    /** Data em que a cápsula/material foi enviada ao laboratório. */
    @Column(name = "data_envio_lab", nullable = false)
    private java.time.LocalDate dataEnvioLaboratorio;

    /** Data em que o laboratório devolveu o material (pode ser nulo/futuro). */
    @Column(name = "data_recebimento_lab")
    private java.time.LocalDate dataRecebimentoLaboratorio;

    /**
     * Construtor padrão vazio.
     * Necessário para o funcionamento correto do framework Hibernate/JPA.
     */
    public Cruzamento() {}

    // --- GETTERS E SETTERS ---
    
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    
    public java.time.LocalDate getDataCadastro() { return dataCadastro; }
    public void setDataCadastro(java.time.LocalDate dataCadastro) { this.dataCadastro = dataCadastro; }

    public String getPlanta1Nome() { return planta1Nome; }
    public void setPlanta1Nome(String planta1Nome) { this.planta1Nome = planta1Nome; }
    
    public String getPlanta1Especie() { return planta1Especie; }
    public void setPlanta1Especie(String planta1Especie) { this.planta1Especie = planta1Especie; }
    
    public String getPlanta1Viabilidade() { return planta1Viabilidade; }
    public void setPlanta1Viabilidade(String planta1Viabilidade) { this.planta1Viabilidade = planta1Viabilidade; }
    
    public String getPlanta1Local() { return planta1Local; }
    public void setPlanta1Local(String planta1Local) { this.planta1Local = planta1Local; }
    
    public String getPlanta1Observacao() { return planta1Observacao; }
    public void setPlanta1Observacao(String planta1Observacao) { this.planta1Observacao = planta1Observacao; }

    public String getPlanta2Nome() { return planta2Nome; }
    public void setPlanta2Nome(String planta2Nome) { this.planta2Nome = planta2Nome; }
    
    public String getPlanta2Especie() { return planta2Especie; }
    public void setPlanta2Especie(String planta2Especie) { this.planta2Especie = planta2Especie; }
    
    public String getPlanta2Viabilidade() { return planta2Viabilidade; }
    public void setPlanta2Viabilidade(String planta2Viabilidade) { this.planta2Viabilidade = planta2Viabilidade; }
    
    public String getPlanta2Local() { return planta2Local; }
    public void setPlanta2Local(String planta2Local) { this.planta2Local = planta2Local; }
    
    public String getPlanta2Observacao() { return planta2Observacao; }
    public void setPlanta2Observacao(String planta2Observacao) { this.planta2Observacao = planta2Observacao; }
    
    public java.time.LocalDate getDataCruzamento() { return dataCruzamento; }
    public void setDataCruzamento(java.time.LocalDate dataCruzamento) { this.dataCruzamento = dataCruzamento; }

    public java.time.LocalDate getDataEnvioLaboratorio() { return dataEnvioLaboratorio; }
    public void setDataEnvioLaboratorio(java.time.LocalDate dataEnvioLaboratorio) { this.dataEnvioLaboratorio = dataEnvioLaboratorio; }

    public java.time.LocalDate getDataRecebimentoLaboratorio() { return dataRecebimentoLaboratorio; }
    public void setDataRecebimentoLaboratorio(java.time.LocalDate dataRecebimentoLaboratorio) { this.dataRecebimentoLaboratorio = dataRecebimentoLaboratorio; }
}