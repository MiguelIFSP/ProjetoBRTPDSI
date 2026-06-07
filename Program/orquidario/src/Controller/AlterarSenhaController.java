/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import View.AlterarSenha;
import java.util.List;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JRootPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author bruno
 */
public class AlterarSenhaController {
    public static boolean AlterarSenha(String email, JFrame parentComponent){
        boolean retorno = false;
        int idUsuario = buscarUsuario(email, parentComponent);
        if(idUsuario > 0){
            /*
            AlterarSenha enviar = new AlterarSenha(parentComponent, true);
            enviar.showEnviando();
            int enviado = LoginController.enviarEmail(email);
            if(enviado >= 0){
                enviar.dispose();
                
                /*AlterarSenha validarPin = new AlterarSenha(this, true);
                boolean validado = validarPin.validar();
                if(validado){
                    validarPin.dispose();
                    
                    AlterarSenha alterar = new AlterarSenha(this, true);
                    alterar.showInputSenha();
                    alterar.setVisible(true);
                }
                else{
                    JOptionPane.showMessageDialog(rootPane, "Código incorredo digitado!\n"
                            + "Digite novamente e clique em avançar");
                }
            }
            else{
                JOptionPane.showMessageDialog(parentComponent, "No momento não foi possível enviar o código de validação para troca de senha.\n"
                        + "Por favor, corrija sua conexão com a internet ou tente novamente mais tarde.");
            }
            */
            retorno = true;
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
}
