package model;

import javax.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "cultivos")
public class Cultivo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // CHAVE ESTRANGEIRA: Relacionamento com a Semente
    @ManyToOne
    @JoinColumn(name = "semente_id", nullable = false)
    private Semente semente;

    @Column(name = "data_inicio", nullable = false)
    private LocalDate dataInicio;

    @Column(name = "qtd_frascos", nullable = false)
    private Integer qtdFrascos;

    @Enumerated(EnumType.STRING)
    @Column(name = "fase_atual", nullable = false)
    private FaseCultivo faseAtual;

    @Column(length = 255)
    private String observacoes;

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