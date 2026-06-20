package model;

import javax.persistence.*;
import java.time.LocalDate;

/**
 * Classe de entidade que representa uma Semente no sistema do Orquidário.
 * Mapeada para a tabela "sementes" no banco de dados.
 * * Esta classe é fundamental para o controle de estoque do laboratório, 
 * registrando as espécies disponíveis, quantidades armazenadas, origens 
 * e as taxas de viabilidade para futuros cruzamentos e cultivos.
 */
@Entity
@Table(name = "sementes")
public class Semente {
    
    @Lob
    @Column(name = "foto", columnDefinition="LONGBLOB")
    private byte[] foto;

    /**
     * Identificador único da semente no banco de dados (Chave Primária).
     * Gerado e incrementado automaticamente pelo banco.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    /**
     * Nome popular ou de identificação comercial da semente/planta.
     * Campo obrigatório.
     */
    @Column(nullable = false, length = 100)
    private String nome;

    /**
     * Espécie botânica da semente (ex: Cattleya walkeriana).
     * Campo obrigatório.
     */
    @Column(nullable = false, length = 100)
    private String especie;

    /**
     * Quantidade atual de sementes disponíveis no estoque do laboratório.
     * Campo obrigatório. Não deve possuir valor negativo.
     */
    @Column(nullable = false)
    private Integer quantidade;

    /**
     * Data em que a cápsula de sementes foi coletada da planta matriz 
     * ou a data em que foi adquirida.
     */
    @Column(name = "data_coleta")
    private LocalDate dataColeta;

    /**
     * Local de origem da semente, nome do fornecedor ou identificação 
     * da planta matriz que a originou.
     */
    @Column(length = 100)
    private String origem;

    /**
     * Indicador da taxa de sucesso esperada para a germinação.
     * Geralmente recebe os valores: "Alta", "Média" ou "Baixa".
     */
    @Column(length = 20)
    private String viabilidade; 

    /**
     * Construtor padrão vazio.
     * Exigido pelo framework Hibernate/JPA para a instanciação correta 
     * ao buscar os dados no banco de dados.
     */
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
    
    public byte[] getFoto() { return foto; }
    public void setFoto(byte[] foto) { this.foto = foto; }
}