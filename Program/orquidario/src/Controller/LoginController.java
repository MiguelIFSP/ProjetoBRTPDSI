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
    public int LoginController(){
        Login login = new Login();
        login.setVisible(true);
        
        //lógica de retornar 1 caso autenticado ou 0 caso contrário
        return 0;
    }
}
