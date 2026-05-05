/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author ALPHA
 */
public enum FaseCultivo {
    SEMEADURA,     // Semente recém colocada no frasco
    GERMINACAO,    // Sementes começaram a brotar (protocormos)
    REPICAGEM,     // Transferência para novos frascos para dar espaço
    ACLIMATACAO,   // Saiu do vidro e foi para a estufa (bandejas)
    FINALIZADO,    // Plantas adultas prontas para venda/cliente
    PERDIDO        // Frascos que sofreram contaminação por fungos/bactérias
}
