/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 * Enum que define os perfis e níveis de permissão dos usuários dentro do sistema.
 * É utilizado para controlar o acesso às funcionalidades, garantindo que apenas 
 * pessoas autorizadas realizem ações sensíveis no Orquidário.
 * * @author ALUNO
 */
public enum NivelAcesso {
    
    /**
     * Nível de acesso máximo (Gerência/Administração).
     * Usuários com este perfil possuem controle total sobre o sistema, podendo acessar 
     * todas as telas, gerar relatórios gerenciais e realizar operações críticas, 
     * como cadastrar, editar ou excluir outros usuários e registros do banco.
     */
    ADMINISTRADOR,
    
    /**
     * Nível de acesso restrito (Rotina de Laboratório/Estufa).
     * Usuários com este perfil realizam as operações do dia a dia, como o manejo de 
     * cultivos, registro de sementes e cruzamentos. Geralmente, possuem restrições 
     * que os impedem de acessar configurações críticas ou excluir registros importantes.
     */
    OPERADOR
}