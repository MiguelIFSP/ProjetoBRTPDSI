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
import javax.swing.SwingWorker; // Adicionada a importação do SwingWorker
import util.EmailUtils;
import model.Usuario;

public class AlterarSenhaController {
    
    private static boolean alterado = false;
    
    /*
     * MUDANÇA IMPORTANTE: O retorno mudou de 'boolean' para 'void'.
     * Como o envio de e-mail agora é assíncrono (segundo plano), este método
     * não "trava" mais esperando o resultado. O fluxo do sistema (abrir a tela de PIN)
     * continua automaticamente dentro do método done() do SwingWorker.
     */
    public void AlterarSenha(String email, JFrame parentComponent){
        int idUsuario = buscarUsuario(email, parentComponent);
        
        if(idUsuario > 0){
            // 1. Instancia e mostra a tela de carregamento animada
            Carregando carregando = new Carregando();
            carregando.setVisible(true);
            
            // 2. Cria o SwingWorker para o trabalho pesado
            SwingWorker<Integer, Void> worker = new SwingWorker<Integer, Void>() {
                
                @Override
                protected Integer doInBackground() throws Exception {
                    // TUDO AQUI RODA EM SEGUNDO PLANO (Não trava a animação)
                    return enviarEmail(email); 
                }

                @Override
                protected void done() {
                    // TUDO AQUI RODA NA TELA PRINCIPAL ASSIM QUE O E-MAIL É ENVIADO
                    
                    // O e-mail foi enviado (ou falhou), então fechamos o loading
                    carregando.dispose();
                    
                    try {
                        // get() recupera o resultado do 'doInBackground' (o PIN gerado ou -1)
                        int enviado = get(); 
                        
                        if(enviado >= 0){
                            // Sucesso! Abre a tela modal para o usuário digitar o PIN
                            AlterarSenha validarPin = new AlterarSenha(parentComponent, true, AlterarSenhaController.this);
                            validarPin.setPin(enviado);
                            validarPin.setEmail(email);
                            validarPin.showInformarPin();
                            validarPin.setVisible(true);
                        }
                        else{
                            JOptionPane.showMessageDialog(parentComponent, 
                                "No momento não foi possível enviar o código de validação para troca de senha.\n"
                              + "Por favor, corrija sua conexão com a internet ou tente novamente mais tarde.");
                        }
                        
                    } catch (Exception e) {
                        JOptionPane.showMessageDialog(parentComponent, 
                            "Ocorreu um erro inesperado na comunicação com o servidor de e-mail.");
                    }
                }
            };
            
            // 3. Dá a ordem para o trabalho em segundo plano começar
            worker.execute(); 
        }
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
                    + "caso o erro persista entre em contato com um usuário\n"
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