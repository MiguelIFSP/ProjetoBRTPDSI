package model;

import javax.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "sementes")
public class Semente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 100)
    private String nome;

    @Column(nullable = false, length = 100)
    private String especie;

    @Column(nullable = false)
    private Integer quantidade;

    @Column(name = "data_coleta")
    private LocalDate dataColeta;

    @Column(length = 100)
    private String origem;

    @Column(length = 20)
    private String viabilidade; // Vai receber: "Alta", "Média" ou "Baixa"

    public Semente() {
    }

    // --- GETTERS E SETTERS ---
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getEspecie() { return especie; }
    public void setEspecie(String especie) { this.especie = especie; }

    public Integer getQuantidade() { return quantidade; }
    public void setQuantidade(Integer quantidade) { this.quantidade = quantidade; }

    public LocalDate getDataColeta() { return dataColeta; }
    public void setDataColeta(LocalDate dataColeta) { this.dataColeta = dataColeta; }

    public String getOrigem() { return origem; }
    public void setOrigem(String origem) { this.origem = origem; }

    public String getViabilidade() { return viabilidade; }
    public void setViabilidade(String viabilidade) { this.viabilidade = viabilidade; }
}