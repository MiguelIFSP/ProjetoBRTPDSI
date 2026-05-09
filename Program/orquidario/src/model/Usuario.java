/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import javax.persistence.*;

/**
 * Classe de entidade que representa um Usuário do sistema do Orquidário.
 * Mapeada para a tabela "usuarios" no banco de dados.
 * Esta classe é responsável por armazenar as credenciais de acesso, 
 * dados pessoais e o nível de permissão (perfil) de quem opera o sistema.
 * * @author ALUNO
 */
@Entity
@Table(name = "usuarios")
public class Usuario {

    /**
     * Identificador único do usuário no banco de dados (Chave Primária).
     * Gerado e incrementado automaticamente pelo banco.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    /**
     * Cadastro de Pessoa Física (CPF) do usuário.
     * É obrigatório e configurado como único (unique = true) para evitar
     * duplicidade de cadastros para a mesma pessoa física.
     */
    @Column(nullable = false, unique = true, length = 14)
    private String cpf;

    /**
     * Nome completo do usuário.
     * Campo obrigatório.
     */
    @Column(nullable = false, length = 100)
    private String nome;
    
    /**
     * Login de acesso ao sistema (geralmente o e-mail do usuário).
     * É obrigatório e único, servindo como a credencial principal na tela de login.
     */
    @Column(nullable = false, unique = true, length = 100)
    private String login; 
    
    /**
     * Senha criptografada do usuário.
     * Por motivos de segurança, o sistema nunca armazena a senha em texto plano,
     * guardando apenas o Hash gerado por algoritmos como o BCrypt.
     */
    @Column(name = "senha_hash", nullable = false, length = 255)
    private String senhaHash; 

    /**
     * Nível de permissão concedido a este usuário no sistema.
     * A anotação @Enumerated(EnumType.STRING) garante que a palavra 
     * (ex: "ADMINISTRADOR", "OPERADOR") seja salva no banco em vez de um número (0, 1).
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "nivel_acesso", nullable = false)
    private NivelAcesso nivelAcesso;

    /**
     * Construtor padrão vazio.
     * Exigido pelo framework Hibernate/JPA para a correta instanciação 
     * ao buscar os dados da tabela no MySQL.
     */
    public Usuario() {
    }

    // --- GETTERS E SETTERS ---

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getSenhaHash() {
        return senhaHash;
    }

    public void setSenhaHash(String senhaHash) {
        this.senhaHash = senhaHash;
    }

    public NivelAcesso getNivelAcesso() {
        return nivelAcesso;
    }

    public void setNivelAcesso(NivelAcesso nivelAcesso) {
        this.nivelAcesso = nivelAcesso;
    }
    
    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }
}