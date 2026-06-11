package model;

import javax.persistence.*;

/**
 * Classe de entidade que representa uma Planta (orquídea em crescimento ou adulta) no estoque.
 */
@Entity
@Table(name = "plantas")
public class Plantas {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 100)
    private String nome;

    @Column(nullable = false, length = 100)
    private String especie;

    @Column(name = "data_aquisicao_plantio", nullable = false)
    private java.time.LocalDate dataAquisicaoPlantio;

    @Column(length = 100)
    private String origem; // Ex: Estufa 2, Comprada do Fornecedor X

    @Column(length = 50)
    private String estagioDesenvolvimento; // Ex: Muda, Jovem, Pré-Floração, Adulta

    @Column(length = 50)
    private String statusSaude; // Ex: Saudável, Em Tratamento, Praga

    @Lob
    @Column(name = "foto", columnDefinition="LONGBLOB")
    private byte[] foto;

    public Plantas() {
    }

    // --- GETTERS E SETTERS ---

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getEspecie() { return especie; }
    public void setEspecie(String especie) { this.especie = especie; }

    public java.time.LocalDate getDataAquisicaoPlantio() { return dataAquisicaoPlantio; }
    public void setDataAquisicaoPlantio(java.time.LocalDate dataAquisicaoPlantio) { this.dataAquisicaoPlantio = dataAquisicaoPlantio; }

    public String getOrigem() { return origem; }
    public void setOrigem(String origem) { this.origem = origem; }

    public String getEstagioDesenvolvimento() { return estagioDesenvolvimento; }
    public void setEstagioDesenvolvimento(String estagioDesenvolvimento) { this.estagioDesenvolvimento = estagioDesenvolvimento; }

    public String getStatusSaude() { return statusSaude; }
    public void setStatusSaude(String statusSaude) { this.statusSaude = statusSaude; }

    public byte[] getFoto() { return foto; }
    public void setFoto(byte[] foto) { this.foto = foto; }
}