/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;

import java.util.Properties;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

/**
 *
 * @author bruno.machado
 */
public class EmailUtils { 
  
    // Substitua pelo seu e-mail e pela Senha de App gerada no Passo 1 (sem os espaços)
    private static final String REMETENTE = "novasoft.contato@gmail.com";
    private static final String SENHA_APP = "roit ardm cmdl uzqy"; 

    public static boolean enviarEmailRecuperacao(String destinatario, String codigoPin) {
        
        // Configurações do Servidor SMTP do Gmail
        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");
        props.put("mail.smtp.ssl.protocols", "TLSv1.2");
        
        // Autenticação da conta
        Session session = Session.getInstance(props, new javax.mail.Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(REMETENTE, SENHA_APP);
            }
        });
        try {
            // Montagem do E-mail
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(REMETENTE));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(destinatario));
            
            // Assunto e Corpo do E-mail
            message.setSubject("Recuperação de Senha - Sistema de Gestão");
            
            String corpoEmail = "Olá!\n\n"
                    + "Você solicitou a recuperação de senha do Sistema do Orquidário.\n\n"
                    + "Seu código de verificação é: " + codigoPin + "\n\n"
                    + "Digite este código no sistema para criar uma nova senha.\n"
                    + "Se não foi você, apenas ignore este e-mail.";
            
            message.setText(corpoEmail);

            // Envio
            Transport.send(message);
            return true; // Retorna verdadeiro se o envio deu certo

        } catch (MessagingException e) {
            System.err.println("Erro ao enviar e-mail: " + e.getMessage());
            return false; // Retorna falso se der erro (ex: sem internet)
        }
    }
    
    // Método utilitário para gerar o PIN de 6 dígitos aleatórios
    public static String gerarPin() {
        int pin = (int) (Math.random() * 900000) + 100000;
        return String.valueOf(pin);
    }
}
