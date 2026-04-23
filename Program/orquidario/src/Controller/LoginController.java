/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import View.Login;

/**
 *
 * @author bruno.machado
 */
public class LoginController {
    public static String getHash(String senha){
        String hash = senha; //transformar senha em Hash
        return hash;
    }
    public void LoginController(){
        
    }
    public static int Entrar(String usuario, String senha){
        //lógica de retornar 1 caso autenticado ou 0 caso contrário
      
        //chamar função de busca do usuário no banco pelo parametro usuario
        String bdUsuario = ""; //atribuir resultado da busca aqui caso exista
        String bdSenha = ""; //atribuir hash da senha, resultado da busca aqui caso exista
        
        //comparar o hash da senha do lblSenha com a variável senha
        if(usuario == bdUsuario && getHash(senha) == bdSenha){
            //configurar sessão do usuário.
            return 1;
        }
        else{
            return 0;
        }
    }
}
