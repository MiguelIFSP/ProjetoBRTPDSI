/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.awt.Window;
import javax.swing.JOptionPane;
import javax.swing.Timer;
import View.Login;
import java.awt.AWTEvent;
import java.awt.Toolkit;
import java.awt.event.AWTEventListener;

/**
 * Classe responsável por gerenciar a sessão do usuário ativo no sistema.
 * Implementa o padrão de projeto Singleton para garantir um único ponto de acesso
 * aos dados do usuário logado durante o ciclo de vida da aplicação.
 * <p>
 * Possui um mecanismo autônomo de monitoramento de inatividade utilizando eventos globais 
 * do AWT (teclado e mouse). Se o usuário não interagir com o sistema dentro do tempo limite, 
 * o encerramento da sessão (logout) é disparado automaticamente por segurança.
 * </p>
 * * @author ALUNO
 */
public class SessaoUsuario {
    
    private static SessaoUsuario instancia;
    private Usuario usuarioLogado;
    
    /** Cronômetro Swing responsável por contar o tempo de inatividade. */
    private Timer timerInatividade;
    
    /** * Tempo limite de inatividade antes do log-out automático.
     * Configurado para 30 minutos em milissegundos (30 * 60 * 1000).
     */
    private final int TEMPO_LIMITE_MS = 30 * 60 * 1000; 
    
    /**
     * Construtor privado para garantir o padrão Singleton.
     * Impede que a classe seja instanciada diretamente fora desta estrutura.
     */
    private SessaoUsuario() {
    }
    
    /**
     * Recupera a instância única e global da classe SessaoUsuario.
     * Caso ainda não exista, ela é criada em tempo de execução (Lazy Initialization).
     * * @return A instância única de SessaoUsuario.
     */
    public static SessaoUsuario getInstancia() {
        if (instancia == null) {
            instancia = new SessaoUsuario();
        }
        return instancia;
    }

    /**
     * Define o usuário que acabou de autenticar-se no sistema e inicia 
     * imediatamente a vigilância do tempo de inatividade.
     * * @param usuarioLogado O objeto Usuario que realizou o login.
     */
    public void setUsuarioLogado(Usuario usuarioLogado) {
        this.usuarioLogado = usuarioLogado;
        iniciarMonitoramentoInatividade();
    }

    /**
     * Recupera o usuário atualmente autenticado na sessão.
     * * @return O objeto Usuario ativo na memória, ou null se ninguém estiver logado.
     */
    public Usuario getUsuarioLogado() {
        return usuarioLogado;
    }

    // --- LÓGICA DE INATIVIDADE ABAIXO ---

    /**
     * Inicia o monitoramento global de periféricos (teclado e mouse) da aplicação.
     * <p>
     * Registra um {@link AWTEventListener} no Toolkit do sistema operacional para interceptar 
     * qualquer movimentação do mouse, cliques ou pressionamento de teclas em qualquer tela. 
     * Qualquer ação do usuário reinicia o cronômetro através do método {@link #resetarTimer()}.
     * Se o tempo limite esgotar, invoca a rotina {@link #realizarLogout()}.
     * </p>
     */
    private void iniciarMonitoramentoInatividade() {
        // 1. Cria o timer. Se o tempo esgote, ele chama o método realizarLogout()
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

    /**
     * Zera a contagem atual do cronômetro de inatividade e reinicia o ciclo de tempo.
     * Este método é chamado toda vez que uma atividade do usuário é interceptada pelo espião global.
     */
    private void resetarTimer() {
        if (timerInatividade != null && timerInatividade.isRunning()) {
            timerInatividade.restart();
        }
    }

    /**
     * Encerra a sessão do usuário de forma forçada e segura.
     * <p>
     * Limpa a referência do usuário logado na memória, desliga o cronômetro de monitoramento, 
     * varre e fecha (faz o dispose) de absolutamente todas as janelas gráficas que estavam abertas, 
     * exibe uma mensagem de alerta e redireciona o fluxo de volta para a tela de Login.
     * </p>
     */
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

        // 4. Abre a tela de Login novamente
        new Login().setVisible(true); 
    }
}