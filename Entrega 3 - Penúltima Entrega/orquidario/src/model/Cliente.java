/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import javax.persistence.*;

/**
 * Classe de entidade que representa um Cliente no sistema do Orquidário.
 * Esta classe é mapeada diretamente para a tabela "clientes" no banco de dados 
 * e armazena os dados de identificação e contato de quem compra ou negocia com o laboratório.
 * * @author ALPHA
 */
@Entity
@Table(name = "clientes")
public class Cliente {

    /**
     * Identificador único do cliente no banco de dados (Chave Primária).
     * Gerado e incrementado automaticamente pelo banco.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    /**
     * Nome completo do cliente. É um campo obrigatório no banco de dados.
     */
    @Column(nullable = false, length = 100)
    private String nome;

    /**
     * Cadastro de Pessoa Física (CPF) do cliente. 
     * É obrigatório e configurado como único (unique = true) para garantir 
     * que um mesmo cliente não seja cadastrado duas vezes no sistema.
     */
    @Column(nullable = false, unique = true, length = 14)
    private String cpf;

    /**
     * Número de telefone de contato do cliente (com DDD).
     */
    @Column(length = 20)
    private String telefone;

    /**
     * Endereço eletrônico (e-mail) para contato com o cliente.
     */
    @Column(length = 100)
    private String email;

    /**
     * Endereço físico completo do cliente (Rua, Número, CEP, Cidade, etc.).
     */
    @Column(length = 255)
    private String endereco;

    /**
     * Construtor padrão vazio.
     * Exigido pelo framework (Hibernate/JPA) para conseguir instanciar a entidade
     * ao buscar os dados no MySQL.
     */
    public Cliente() {
    }

    // --- GETTERS E SETTERS ---
    
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }

    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getEndereco() { return endereco; }
    public void setEndereco(String endereco) { this.endereco = endereco; }
}