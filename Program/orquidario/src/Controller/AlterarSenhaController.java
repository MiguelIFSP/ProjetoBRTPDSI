/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import View.AlterarSenha;
import View.Carregando;
import java.security.SecureRandom;
import java.util.List;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JRootPane;
import javax.swing.table.DefaultTableModel;
import util.EmailUtils;
import Controller.UsuarioController;
import model.NivelAcesso;
import model.Usuario;

/**
 *
 * @author bruno
 */
public class AlterarSenhaController {
    private static boolean alterado = false;
    public boolean AlterarSenha(String email, JFrame parentComponent){
        boolean retorno = false;
        int idUsuario = buscarUsuario(email, parentComponent);
        if(idUsuario > 0){
            Carregando carregando = new Carregando();
            carregando.setVisible(true);
            
            int enviado = enviarEmail(email);
            if(enviado >= 0){
                carregando.dispose();
                AlterarSenha validarPin = new AlterarSenha(parentComponent, true, this);
                validarPin.setPin(enviado);
                validarPin.setEmail(email);
                validarPin.showInformarPin();
                validarPin.setVisible(true);
                
                retorno = alterado;
            }
            else{
                JOptionPane.showMessageDialog(parentComponent, "No momento não foi possível enviar o código de validação para troca de senha.\n"
                        + "Por favor, corrija sua conexão com a internet ou tente novamente mais tarde.");
            }
        }
        else{
            retorno = false;
        }
        return retorno;
    }
    
    public static boolean alterarSenhaNoBanco(String email, AlterarSenha parentComponent, String senha){
        boolean retorno = false;
        try{
            Controller.UsuarioController controller = new Controller.UsuarioController();
            List<model.Usuario> lista = controller.buscarUsuarios(email);
            if(lista.size() == 0){
                JOptionPane.showMessageDialog(parentComponent,
                    "Não foi encontrado um usuário com esse e-mail no sistema!\n"
                    + "\nPor favor, corrija o e-mail inserido na tela de Login e\n"
                    + "caso o erro perista entre em contato com um usuário\n"
                    + "Administrador do Sistema!");
                retorno = false;
            } else if(lista.size() == 1){
                try{
                    model.Usuario usuario = lista.getFirst();
                    controller.atualizarUsuario(usuario.getId(), usuario.getNome(), usuario.getCpf(), usuario.getLogin(), usuario.getNivelAcesso(), senha);
                    alterado = true;
                    retorno = true;
                } catch (Exception e) {
                    alterado = false;
                    retorno = false;
                }
            } else if(lista.size() > 1){
                JOptionPane.showMessageDialog(parentComponent,
                    "Foi encontrado mais de um usuário com esse e-mail no sistema!\n"
                    + "\nPor favor, entre em contato com um\n"
                    + "usuário Administrador do Sistema!");
                retorno = false;
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(parentComponent,
                    "Houve um erro ao tentar buscar seu usuário no sistema!\n"
                    + "\nPor favor, tente novamente mais tarde e caso o\n"
                    + "erro persista, entre em contato com o suporte!");
            retorno = false;
        }
        return retorno;
    }
    
    
    /*
    Função de buscar usuário informado na tela de login para alterar senha
    Executa: Busca usuário pelo e-mail
    Retorna:
     - Retorna 0 caso não encontre nenhum usuário com aquele e-mail;
     - Retorna -1 caso encontre mais de um usuário com aquele e-mail;
     - Retorna -2 caso haja erro na busca ou processamento da resposta
       do banco;
     - Retorna um inteiro sendo o ID do usuário encontrado com aquele e-mail.
    */
    public static int buscarUsuario(String termoPesquisa, JFrame parentConponent) {
        int retorno = -2;
        try {
            Controller.UsuarioController controller = new Controller.UsuarioController();
            List<model.Usuario> lista = controller.buscarUsuarios(termoPesquisa);
            
            if(lista.size() == 0){
                JOptionPane.showMessageDialog(parentConponent,
                    "Não foi encontrado um usuário com esse e-mail no sistema!\n"
                    + "\nPor favor, corrija o e-mail inserido na tela de Login e\n"
                    + "caso o erro perista entre em contato com um usuário\n"
                    + "Administrador do Sistema!");
                retorno = 0;
            } else if(lista.size() == 1){
                retorno = lista.get(0).getId();
            } else if(lista.size() > 1){
                JOptionPane.showMessageDialog(parentConponent,
                    "Foi encontrado mais de um usuário com esse e-mail no sistema!\n"
                    + "\nPor favor, entre em contato com um\n"
                    + "usuário Administrador do Sistema!");
                retorno = -1;
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(parentConponent,
                    "Houve um erro ao tentar buscar seu usuário no sistema!\n"
                    + "\nPor favor, tente novamente mais tarde e caso o\n"
                    + "erro persista, entre em contato com o suporte!");
            retorno = -2;
        }
        return retorno;
    }
    
    //retorna o pin enviado via e-mail ou
    //-1 caso não consiga enviar.
    public static int enviarEmail(String email){
        // 1. Instancia o gerador de números aleatórios seguro
        SecureRandom random = new SecureRandom();

        // 2. Gera um número entre 100.000 e 999.999
        // O nextInt(900000) gera de 0 a 899.999. Somando 100.000 garantimos que sempre terá 6 dígitos.
        int numeroPin = 100000 + random.nextInt(900000); 
       
        // 3. Converte o número para String
        String pin = String.valueOf(numeroPin);

        // 4. Envia o e-mail com o PIN gerado
        boolean enviado = EmailUtils.enviarEmailRecuperacao(email, pin);
        
        if(enviado){
            return numeroPin;
        }
        else{
            return -1;
        }
    }
    public boolean getAlterado(){
        return this.alterado;
    }
}
