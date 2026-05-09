package model;

import javax.persistence.*;
import java.time.LocalDate;

/**
 * Classe de entidade que representa um lote de Cultivo no sistema do Orquidário.
 * Mapeada para a tabela "cultivos" no banco de dados.
 * * Um cultivo representa o processo prático de plantar as sementes no laboratório ou estufa.
 * Cada lote de cultivo está obrigatoriamente vinculado a uma Semente específica.
 */
@Entity
@Table(name = "cultivos")
public class Cultivo {

    /**
     * Identificador único do lote de cultivo no banco de dados (Chave Primária).
     * Gerado e incrementado automaticamente.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    /**
     * Chave Estrangeira (Relacionamento Muitos-para-Um).
     * Vincula este lote de cultivo à semente exata que foi utilizada.
     * Mapeado para a coluna "semente_id" no banco de dados.
     */
    @ManyToOne
    @JoinColumn(name = "semente_id", nullable = false)
    private Semente semente;

    /**
     * Data em que o processo de cultivo/semeadura foi efetivamente iniciado.
     */
    @Column(name = "data_inicio", nullable = false)
    private LocalDate dataInicio;

    /**
     * Quantidade de frascos ou recipientes de laboratório que este lote de cultivo ocupou.
     */
    @Column(name = "qtd_frascos", nullable = false)
    private Integer qtdFrascos;

    /**
     * Estágio atual do desenvolvimento das plantas neste lote de cultivo 
     * (ex: SEMEADURA, GERMINACAO, DESENVOLVIMENTO, PERDIDO).
     * A anotação @Enumerated(EnumType.STRING) garante que o nome da fase seja salvo 
     * como texto no banco de dados, facilitando a leitura.
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "fase_atual", nullable = false)
    private FaseCultivo faseAtual;

    /**
     * Observações adicionais, anotações de perdas, contaminações ou histórico 
     * geral sobre o desenvolvimento deste lote.
     */
    @Column(length = 255)
    private String observacoes;

    /**
     * Construtor padrão vazio.
     * Exigido pelo framework Hibernate/JPA para a instanciação correta dos dados vindos do banco.
     */
    public Cultivo() {
    }

    // --- GETTERS E SETTERS ---
    
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public Semente getSemente() { return semente; }
    public void setSemente(Semente semente) { this.semente = semente; }

    public LocalDate getDataInicio() { return dataInicio; }
    public void setDataInicio(LocalDate dataInicio) { this.dataInicio = dataInicio; }

    public Integer getQtdFrascos() { return qtdFrascos; }
    public void setQtdFrascos(Integer qtdFrascos) { this.qtdFrascos = qtdFrascos; }

    public FaseCultivo getFaseAtual() { return faseAtual; }
    public void setFaseAtual(FaseCultivo faseAtual) { this.faseAtual = faseAtual; }

    public String getObservacoes() { return observacoes; }
    public void setObservacoes(String observacoes) { this.observacoes = observacoes; }
}