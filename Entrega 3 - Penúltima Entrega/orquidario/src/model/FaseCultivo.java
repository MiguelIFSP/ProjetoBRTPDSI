/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 * Enum que representa as diferentes fases do ciclo de vida de um cultivo de orquídeas 
 * no laboratório (in vitro) e na estufa (ex vitro).
 * Serve para rastrear exatamente em qual estágio de desenvolvimento um lote se encontra.
 * * @author ALPHA
 */
public enum FaseCultivo {
    
    /**
     * Fase inicial do processo.
     * Representa as sementes que foram recém-semeadas nos frascos contendo o meio de cultura.
     */
    SEMEADURA,     
    
    /**
     * Fase de desenvolvimento inicial.
     * Indica que as sementes começaram a brotar e formaram os protocormos (estruturas verdes iniciais).
     */
    GERMINACAO,    
    
    /**
     * Fase de crescimento e espaçamento.
     * Representa a transferência das pequenas mudas para novos frascos com meio de cultura fresco,
     * garantindo mais espaço e nutrientes para o desenvolvimento.
     */
    REPICAGEM,     
    
    /**
     * Fase de transição para o ambiente externo (ex vitro).
     * As mudas saem do ambiente estéril do vidro e vão para as bandejas/vasos na estufa,
     * adaptando-se à temperatura e umidade reais do orquidário.
     */
    ACLIMATACAO,   
    
    /**
     * Fase de conclusão com sucesso.
     * As plantas atingiram a fase adulta ou o tamanho comercial ideal, 
     * estando prontas para a venda ou entrega ao cliente.
     */
    FINALIZADO,    
    
    /**
     * Fase de encerramento por perda.
     * Indica que os frascos ou lotes sofreram algum tipo de contaminação 
     * (por fungos ou bactérias) ou não vingaram, necessitando descarte.
     */
    PERDIDO        
}