/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;
import java.awt.Window;
import javax.swing.JOptionPane;
import javax.swing.Timer;
import model.Usuario;
import View.Login;
import java.awt.AWTEvent;
import java.awt.Toolkit;
import java.awt.event.AWTEventListener;

/**
 *
 * @author ALUNO
 */
public class SessaoUsuario {
    private static SessaoUsuario instancia;
    private Usuario usuarioLogado;
    
    // O relógio que vai contar o tempo de inatividade
    private Timer timerInatividade;
    
    // Tempo limite em milissegundos (Ex: 30 minutos = 30 * 60 * 1000)
    // Para testar e ver funcionando rápido, coloque 5000 (5 segundos)
    private final int TEMPO_LIMITE_MS = 30 * 60 * 1000; 
    
    private SessaoUsuario() {
        // Construtor privado (Singleton)
    }
    
    public static SessaoUsuario getInstancia() {
        if (instancia == null) {
            instancia = new SessaoUsuario();
        }
        return instancia;
    }

    public void setUsuarioLogado(Usuario usuarioLogado) {
        this.usuarioLogado = usuarioLogado;
        // Assim que o usuário faz login, começamos a vigiar o tempo
        iniciarMonitoramentoInatividade();
    }

    public Usuario getUsuarioLogado() {
        return usuarioLogado;
    }

    // --- LÓGICA DE INATIVIDADE ABAIXO ---

    private void iniciarMonitoramentoInatividade() {
        // 1. Cria o timer. Se o tempo esgotar, ele chama o método realizarLogout()
        timerInatividade = new Timer(TEMPO_LIMITE_MS, evt -> realizarLogout());
        timerInatividade.setRepeats(false); // Só dispara uma vez
        timerInatividade.start();

        // 2. Cria o "espião" global de teclado e mouse
        Toolkit.getDefaultToolkit().addAWTEventListener(new AWTEventListener() {
            @Override
            public void eventDispatched(AWTEvent event) {
                // Se o usuário mexer o mouse ou digitar, nós reiniciamos o cronômetro
                resetarTimer();
            }
        }, AWTEvent.KEY_EVENT_MASK | AWTEvent.MOUSE_EVENT_MASK | AWTEvent.MOUSE_MOTION_EVENT_MASK);
    }

    private void resetarTimer() {
        // Se o timer estiver rodando, zera a contagem e começa de novo
        if (timerInatividade != null && timerInatividade.isRunning()) {
            timerInatividade.restart();
        }
    }

    public void realizarLogout() {
        // 1. Limpa o usuário da memória e para o cronômetro
        this.usuarioLogado = null;
        if (timerInatividade != null) {
            timerInatividade.stop();
        }

        // 2. Fecha todas as janelas abertas do sistema (telas, modais, etc)
        for (Window janela : Window.getWindows()) {
            janela.dispose();
        }

        // 3. Avisa o usuário
        JOptionPane.showMessageDialog(null, 
            "Sua sessão expirou por inatividade. Faça login novamente.", 
            "Sessão Expirada", 
            JOptionPane.WARNING_MESSAGE);

        // 4. Abre a tela de Login novamente (Substitua "TelaLogin" pelo nome da sua classe)
        new Login().setVisible(true); 
    }
}

