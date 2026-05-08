/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;
import javax.persistence.*;

/**
 *
 * @author ALPHA
 */
@Entity
@Table(name = "cruzamentos")
public class Cruzamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(name = "data_cadastro")
    private java.time.LocalDate dataCadastro;

    // --- PLANTA 1 (MATRIZ) ---
    @Column(length = 100) private String planta1Nome;
    @Column(length = 100) private String planta1Especie;
    @Column(length = 20)  private String planta1Viabilidade;
    @Column(length = 100) private String planta1Local;
    @Column(length = 255) private String planta1Observacao;

    // --- PLANTA 2 (PÓLEN) ---
    @Column(length = 100) private String planta2Nome;
    @Column(length = 100) private String planta2Especie;
    @Column(length = 20)  private String planta2Viabilidade;
    @Column(length = 100) private String planta2Local;
    @Column(length = 255) private String planta2Observacao;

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
}