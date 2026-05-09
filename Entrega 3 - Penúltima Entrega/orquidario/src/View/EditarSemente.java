/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */
package View;

import java.awt.Font;
import java.io.InputStream;
import javax.swing.JOptionPane;

/**
 * Interface gráfica modal para a edição de Sementes e Plantas do estoque.
 * <p>
 * A classe {@code EditarSemente} permite a alteração dos dados de um registro botânico 
 * previamente cadastrado. Ao ser instanciada, recupera as informações originais do banco, 
 * preenche os campos do formulário automaticamente e permite a atualização de propriedades 
 * como espécie, viabilidade e quantidade através do {@link Controller.SementeController}.
 * </p>
 *
 * @author bruno
 * @version 1.0
 */
public class EditarSemente extends javax.swing.JDialog {

    /**
     * Carrega e aplica as fontes tipográficas customizadas da identidade visual do orquidário.
     * <p>
     * Substitui as fontes padrão do Swing por PlayFair Display e Montserrat, mantendo a 
     * harmonia visual com os demais módulos do sistema.
     * </p>
     */
    private void aplicarFonteCustomizada() {
        try {
            // 1. Aponta para o caminho onde a fonte está no seu projeto
            // O caminho deve começar com "/" seguido da estrutura de pacotes
            InputStream playFair = getClass().getResourceAsStream("/fonts/PlayFairDisplay-VariableFont_wght.ttf");
            InputStream montSerrat = getClass().getResourceAsStream("/fonts/Montserrat-VariableFont_wght.ttf");
            
            // 2. Cria a fonte a partir do arquivo
            Font fontePFBase = Font.createFont(Font.TRUETYPE_FONT, playFair);
            Font fonteMSBase = Font.createFont(Font.TRUETYPE_FONT, montSerrat);
            
            // 3. Deriva a fonte para o tamanho e estilo desejados (ex: 36f é o tamanho em float)
            Font fonteTitulo = fontePFBase.deriveFont(Font.BOLD, 48f);
            Font fonteTitulomain = fontePFBase.deriveFont(Font.BOLD, 30f);
            Font fonteLabel = fonteMSBase.deriveFont(Font.BOLD, 15f);
            Font fonteTextField = fonteMSBase.deriveFont(Font.BOLD, 13f);
            
            // 4. Aplica aos seus JLabels (substitua pelos nomes reais das suas variáveis)
            lblNovoUsuario.setFont(fonteTitulomain);
            
            lblNome.setFont(fonteLabel);
            txtNome.setFont(fonteTextField);
            
            lblCpf.setFont(fonteLabel);
            txtEspecie.setFont(fonteTextField);
            
            lblEmail.setFont(fonteLabel);
            txtQuantidade.setFont(fonteTextField);
            
            lblNivelAcesso.setFont(fonteLabel);
            cmbViabilidade.setFont(fonteTextField);
            
            lblLogin.setFont(fonteLabel);
            txtDataColeta.setFont(fonteTextField);
            
            btnNovo.setFont(fonteTextField);
            btnCancelar.setFont(fonteTextField);
        } catch (Exception e) {
            System.err.println("Erro ao carregar a fonte: " + e.getMessage());
            // Se der erro, o Java continuará usando a fonte padrão do sistema
        }
    }
   
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(EditarSemente.class.getName());

    /**
     * Creates new form NovoUsuario1
     */
    
    
    /**
     * Identificador único (Chave Primária) da semente que está em processo de edição.
     */
    // Guarda o ID da semente que estamos alterando
    private Integer idSementeEdicao;

    /**
     * Construtor principal da tela de edição de Sementes.
     * <p>
     * Além de inicializar os componentes gráficos gerados pelo Swing, este construtor 
     * recebe um objeto {@link model.Semente}. Caso o objeto seja válido, armazena o seu ID 
     * na memória da classe e popula os campos de texto com os dados atuais (nome, espécie, 
     * quantidade formatada e data). Aplica diretamente a cor dourada, indicando que os 
     * campos contêm dados reais e não placeholders.
     * </p>
     *
     * @param parent  O formulário pai (Frame) que invocou o diálogo.
     * @param modal   Define se a janela suspende a execução da tela de fundo.
     * @param semente Objeto com os dados completos obtidos do banco de dados.
     */
    public EditarSemente(java.awt.Frame parent, boolean modal, model.Semente semente) {
        super(parent, modal);
        initComponents();
        
        if (semente != null) {
            this.idSementeEdicao = semente.getId();
            
            // Formatador para transformar a data do banco em texto para a tela
            java.time.format.DateTimeFormatter formatador = java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy");
            
            // Preenche os campos
            txtNome.setText(semente.getNome());
            txtEspecie.setText(semente.getEspecie());
            txtQuantidade.setText(String.valueOf(semente.getQuantidade()));
            txtDataColeta.setText(semente.getDataColeta().format(formatador));
            txtOrigem.setText(semente.getOrigem());
            cmbViabilidade.setSelectedItem(semente.getViabilidade());
            
            // Deixa tudo dourado tirando a cor do placeholder
            java.awt.Color dourado = new java.awt.Color(212, 175, 55);
            txtNome.setForeground(dourado);
            txtEspecie.setForeground(dourado);
            txtQuantidade.setForeground(dourado);
            txtDataColeta.setForeground(dourado);
            txtOrigem.setForeground(dourado);
        }
    }
    
    /**
     * Construtor secundário padrão exigido pela arquitetura do NetBeans.
     *
     * @param parent O formulário pai.
     * @param modal  Estado de modalidade.
     */
    public EditarSemente(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        aplicarFonteCustomizada();
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlBackground = new javax.swing.JPanel();
        lblNovoUsuario = new javax.swing.JLabel();
        pnlLinhaDecorativa = new javax.swing.JPanel();
        lblNome = new javax.swing.JLabel();
        txtNome = new javax.swing.JTextField();
        lblCpf = new javax.swing.JLabel();
        txtEspecie = new javax.swing.JTextField();
        lblEmail = new javax.swing.JLabel();
        txtQuantidade = new javax.swing.JTextField();
        lblNivelAcesso = new javax.swing.JLabel();
        cmbViabilidade = new javax.swing.JComboBox<>();
        lblLogin = new javax.swing.JLabel();
        txtDataColeta = new javax.swing.JTextField();
        btnNovo = new javax.swing.JButton();
        btnCancelar = new javax.swing.JButton();
        txtOrigem = new javax.swing.JTextField();
        lblLogin1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(460, 316));

        pnlBackground.setBackground(new java.awt.Color(10, 10, 10));
        pnlBackground.setForeground(new java.awt.Color(212, 175, 55));
        pnlBackground.setMinimumSize(new java.awt.Dimension(460, 316));

        lblNovoUsuario.setBackground(new java.awt.Color(10, 10, 10));
        lblNovoUsuario.setForeground(new java.awt.Color(212, 175, 55));
        lblNovoUsuario.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblNovoUsuario.setText("Editar Semente");
        lblNovoUsuario.setToolTipText("");
        lblNovoUsuario.setHorizontalTextPosition(javax.swing.SwingConstants.LEFT);

        pnlLinhaDecorativa.setBackground(new java.awt.Color(217, 175, 55));
        pnlLinhaDecorativa.setMinimumSize(new java.awt.Dimension(80, 10));
        pnlLinhaDecorativa.setPreferredSize(new java.awt.Dimension(99, 11));

        javax.swing.GroupLayout pnlLinhaDecorativaLayout = new javax.swing.GroupLayout(pnlLinhaDecorativa);
        pnlLinhaDecorativa.setLayout(pnlLinhaDecorativaLayout);
        pnlLinhaDecorativaLayout.setHorizontalGroup(
            pnlLinhaDecorativaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        pnlLinhaDecorativaLayout.setVerticalGroup(
            pnlLinhaDecorativaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 10, Short.MAX_VALUE)
        );

        lblNome.setBackground(new java.awt.Color(10, 10, 10));
        lblNome.setForeground(new java.awt.Color(212, 175, 55));
        lblNome.setText("Nome:");

        txtNome.setBackground(new java.awt.Color(10, 10, 10));
        txtNome.setForeground(new java.awt.Color(106, 78, 28));
        txtNome.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(212, 175, 55), 1, true));
        txtNome.setMinimumSize(new java.awt.Dimension(64, 26));
        txtNome.setPreferredSize(new java.awt.Dimension(70, 26));
        txtNome.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txtNomeFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                txtNomeFocusLost(evt);
            }
        });

        lblCpf.setBackground(new java.awt.Color(10, 10, 10));
        lblCpf.setForeground(new java.awt.Color(212, 175, 55));
        lblCpf.setText("Espécie");

        txtEspecie.setBackground(new java.awt.Color(10, 10, 10));
        txtEspecie.setForeground(new java.awt.Color(106, 78, 28));
        txtEspecie.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(212, 175, 55), 1, true));
        txtEspecie.setMinimumSize(new java.awt.Dimension(64, 26));
        txtEspecie.setPreferredSize(new java.awt.Dimension(70, 26));
        txtEspecie.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txtEspecieFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                txtEspecieFocusLost(evt);
            }
        });

        lblEmail.setBackground(new java.awt.Color(10, 10, 10));
        lblEmail.setForeground(new java.awt.Color(212, 175, 55));
        lblEmail.setText("Quantidade");

        txtQuantidade.setBackground(new java.awt.Color(10, 10, 10));
        txtQuantidade.setForeground(new java.awt.Color(106, 78, 28));
        txtQuantidade.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(212, 175, 55), 1, true));
        txtQuantidade.setMinimumSize(new java.awt.Dimension(64, 26));
        txtQuantidade.setPreferredSize(new java.awt.Dimension(70, 26));
        txtQuantidade.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txtQuantidadeFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                txtQuantidadeFocusLost(evt);
            }
        });

        lblNivelAcesso.setBackground(new java.awt.Color(10, 10, 10));
        lblNivelAcesso.setForeground(new java.awt.Color(212, 175, 55));
        lblNivelAcesso.setText("Viabilidade");

        cmbViabilidade.setBackground(new java.awt.Color(10, 10, 10));
        cmbViabilidade.setForeground(new java.awt.Color(106, 78, 28));
        cmbViabilidade.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Alta", "Média", "Baixa" }));
        cmbViabilidade.addItemListener(this::cmbViabilidadeItemStateChanged);

        lblLogin.setBackground(new java.awt.Color(10, 10, 10));
        lblLogin.setForeground(new java.awt.Color(212, 175, 55));
        lblLogin.setText("Data de Coleta");

        txtDataColeta.setBackground(new java.awt.Color(10, 10, 10));
        txtDataColeta.setForeground(new java.awt.Color(106, 78, 28));
        txtDataColeta.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(212, 175, 55), 1, true));
        txtDataColeta.setMinimumSize(new java.awt.Dimension(64, 26));
        txtDataColeta.setPreferredSize(new java.awt.Dimension(70, 26));
        txtDataColeta.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txtDataColetaFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                txtDataColetaFocusLost(evt);
            }
        });

        btnNovo.setBackground(new java.awt.Color(212, 175, 55));
        btnNovo.setForeground(new java.awt.Color(10, 10, 10));
        btnNovo.setText("Salvar");
        btnNovo.setMaximumSize(new java.awt.Dimension(100, 25));
        btnNovo.setMinimumSize(new java.awt.Dimension(100, 25));
        btnNovo.setPreferredSize(new java.awt.Dimension(100, 25));
        btnNovo.addActionListener(this::btnNovoActionPerformed);

        btnCancelar.setBackground(new java.awt.Color(10, 10, 10));
        btnCancelar.setForeground(new java.awt.Color(212, 22, 35));
        btnCancelar.setText("Cancelar");
        btnCancelar.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnCancelar.setMaximumSize(new java.awt.Dimension(100, 25));
        btnCancelar.setMinimumSize(new java.awt.Dimension(100, 25));
        btnCancelar.setPreferredSize(new java.awt.Dimension(100, 25));
        btnCancelar.addActionListener(this::btnCancelarActionPerformed);

        txtOrigem.setBackground(new java.awt.Color(10, 10, 10));
        txtOrigem.setForeground(new java.awt.Color(106, 78, 28));
        txtOrigem.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(212, 175, 55), 1, true));
        txtOrigem.setMinimumSize(new java.awt.Dimension(64, 26));
        txtOrigem.setPreferredSize(new java.awt.Dimension(70, 26));
        txtOrigem.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txtOrigemFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                txtOrigemFocusLost(evt);
            }
        });

        lblLogin1.setBackground(new java.awt.Color(10, 10, 10));
        lblLogin1.setForeground(new java.awt.Color(212, 175, 55));
        lblLogin1.setText("Origem");

        javax.swing.GroupLayout pnlBackgroundLayout = new javax.swing.GroupLayout(pnlBackground);
        pnlBackground.setLayout(pnlBackgroundLayout);
        pnlBackgroundLayout.setHorizontalGroup(
            pnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlBackgroundLayout.createSequentialGroup()
                .addGroup(pnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(pnlBackgroundLayout.createSequentialGroup()
                            .addGap(65, 65, 65)
                            .addComponent(lblNome)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(txtNome, javax.swing.GroupLayout.PREFERRED_SIZE, 285, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(pnlBackgroundLayout.createSequentialGroup()
                            .addGap(25, 25, 25)
                            .addGroup(pnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(lblNovoUsuario)
                                .addComponent(pnlLinhaDecorativa, javax.swing.GroupLayout.PREFERRED_SIZE, 76, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(pnlBackgroundLayout.createSequentialGroup()
                        .addGap(50, 50, 50)
                        .addComponent(lblCpf)
                        .addGap(18, 18, 18)
                        .addComponent(txtEspecie, javax.swing.GroupLayout.PREFERRED_SIZE, 285, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlBackgroundLayout.createSequentialGroup()
                        .addGap(10, 10, 10)
                        .addComponent(lblNivelAcesso)
                        .addGap(15, 15, 15)
                        .addComponent(cmbViabilidade, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(32, 32, 32)
                        .addComponent(btnNovo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnCancelar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnlBackgroundLayout.createSequentialGroup()
                        .addGap(33, 33, 33)
                        .addComponent(lblEmail)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtQuantidade, javax.swing.GroupLayout.PREFERRED_SIZE, 285, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnlBackgroundLayout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addComponent(lblLogin)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtDataColeta, javax.swing.GroupLayout.PREFERRED_SIZE, 285, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnlBackgroundLayout.createSequentialGroup()
                        .addGap(49, 49, 49)
                        .addComponent(lblLogin1)
                        .addGap(18, 18, 18)
                        .addComponent(txtOrigem, javax.swing.GroupLayout.PREFERRED_SIZE, 285, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(68, Short.MAX_VALUE))
        );
        pnlBackgroundLayout.setVerticalGroup(
            pnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlBackgroundLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblNovoUsuario)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(pnlLinhaDecorativa, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(23, 23, 23)
                .addGroup(pnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtNome, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblNome))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtEspecie, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblCpf))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtQuantidade, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblEmail))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtDataColeta, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblLogin))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 9, Short.MAX_VALUE)
                .addGroup(pnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtOrigem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblLogin1))
                .addGap(18, 18, 18)
                .addGroup(pnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cmbViabilidade, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblNivelAcesso)
                    .addComponent(btnNovo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCancelar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(49, 49, 49))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pnlBackground, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlBackground, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /**
     * Remove o placeholder do campo Nome e ajusta a cor da fonte para edição.
     * @param evt Evento de foco.
     */
    private void txtNomeFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtNomeFocusGained
        // Tira o place Holder e volta a cor da fonte ao normal
        if (txtNome.getText().equals("Ex.: João da Silva")) {
            txtNome.setText("");
            txtNome.setForeground(new java.awt.Color(212, 175, 55));
        }
    }//GEN-LAST:event_txtNomeFocusGained

    /**
     * Restaura o placeholder do campo Nome caso o utilizador deixe-o vazio.
     * @param evt Evento de foco.
     */
    private void txtNomeFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtNomeFocusLost
        // Adiciona novamente o Place Holder com a cor mais escura
        if (txtNome.getText().isEmpty()) {
            txtNome.setForeground(new java.awt.Color(106, 78, 28));
            txtNome.setText("Ex.: João da Silva");
        }
    }//GEN-LAST:event_txtNomeFocusLost

    /**
     * Remove o placeholder do campo Espécie e ajusta a cor para edição.
     * @param evt Evento de foco.
     */
    private void txtEspecieFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtEspecieFocusGained
        // Tira o place Holder e volta a cor da fonte ao normal
        if (txtEspecie.getText().equals("Ex.: 12312312312")) {
            txtEspecie.setText("");
            txtEspecie.setForeground(new java.awt.Color(212, 175, 55));
        }
    }//GEN-LAST:event_txtEspecieFocusGained

    /**
     * Restaura o placeholder do campo Espécie.
     * @param evt Evento de foco.
     */
    private void txtEspecieFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtEspecieFocusLost
        // Adiciona novamente o Place Holder com a cor mais escura
        if (txtEspecie.getText().isEmpty()) {
            txtEspecie.setForeground(new java.awt.Color(106, 78, 28));
            txtEspecie.setText("Ex.: 12312312312");
        }
    }//GEN-LAST:event_txtEspecieFocusLost

    /**
     * Remove o placeholder do campo Quantidade.
     * @param evt Evento de foco.
     */
    private void txtQuantidadeFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtQuantidadeFocusGained
        // Tira o place Holder e volta a cor da fonte ao normal
        if (txtQuantidade.getText().equals("Ex.: joao.silva@dominio.com")) {
            txtQuantidade.setText("");
            txtQuantidade.setForeground(new java.awt.Color(212, 175, 55));
        }
    }//GEN-LAST:event_txtQuantidadeFocusGained

    /**
     * Restaura o placeholder numérico do campo Quantidade.
     * @param evt Evento de foco.
     */
    private void txtQuantidadeFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtQuantidadeFocusLost
        // Adiciona novamente o Place Holder com a cor mais escura
        if (txtQuantidade.getText().isEmpty()) {
            txtQuantidade.setForeground(new java.awt.Color(106, 78, 28));
            txtQuantidade.setText("Ex.: joao.silva@dominio.com");
        }
    }//GEN-LAST:event_txtQuantidadeFocusLost

    /**
     * Modifica a cor do texto da caixa de Viabilidade quando uma nova opção válida é selecionada.
     * @param evt Evento de mudança de estado.
     */
    private void cmbViabilidadeItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cmbViabilidadeItemStateChanged
        if(cmbViabilidade.toString().equals("Selecione")){
            cmbViabilidade.setForeground(new java.awt.Color(106, 78, 28));
        }
        else{
            cmbViabilidade.setForeground(new java.awt.Color(212, 175, 55));
        }
    }//GEN-LAST:event_cmbViabilidadeItemStateChanged

    /**
     * Remove o placeholder de formatação de data do campo correspondente.
     * @param evt Evento de foco.
     */
    private void txtDataColetaFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtDataColetaFocusGained
        // Tira o place Holder e volta a cor da fonte ao normal
        if (txtDataColeta.getText().equals("Ex.: joao.silva")) {
            txtDataColeta.setText("");
            txtDataColeta.setForeground(new java.awt.Color(212, 175, 55));
        }
    }//GEN-LAST:event_txtDataColetaFocusGained

    /**
     * Restaura a dica visual de formato de data se o campo ficar vazio.
     * @param evt Evento de foco.
     */
    private void txtDataColetaFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtDataColetaFocusLost
        // Adiciona novamente o Place Holder com a cor mais escura
        if (txtDataColeta.getText().isEmpty()) {
            txtDataColeta.setForeground(new java.awt.Color(106, 78, 28));
            txtDataColeta.setText("Ex.: joao.silva");
        }
    }//GEN-LAST:event_txtDataColetaFocusLost

    /**
     * Executa a atualização dos dados da semente no banco de dados.
     * <p>
     * Coleta os textos editados pelo usuário na interface, converte as strings para os tipos 
     * corretos (Integer para quantidade, LocalDate para a data) e aciona o 
     * {@link Controller.SementeController#atualizarSemente} passando o {@code idSementeEdicao} 
     * associado a este registro para a instrução UPDATE de SQL. 
     * Após o sucesso, encerra e descarta a janela.
     * </p>
     *
     * @param evt Evento de clique do botão "Salvar".
     */
    private void btnNovoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNovoActionPerformed
    try {
            String nome = txtNome.getText();
            String especie = txtEspecie.getText();
            Integer quantidade = Integer.parseInt(txtQuantidade.getText());
            
            java.time.format.DateTimeFormatter formatador = java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy");
            java.time.LocalDate dataColeta = java.time.LocalDate.parse(txtDataColeta.getText(), formatador);
            
            String origem = txtOrigem.getText();
            String viabilidade = cmbViabilidade.getSelectedItem().toString();

            // Manda o Controller atualizar
            Controller.SementeController controller = new Controller.SementeController();
            controller.atualizarSemente(idSementeEdicao, nome, especie, quantidade, dataColeta, origem, viabilidade);

            javax.swing.JOptionPane.showMessageDialog(this, "Estoque de sementes atualizado com sucesso!");
            this.dispose();

        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Erro ao atualizar: " + e.getMessage(), "Erro", javax.swing.JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnNovoActionPerformed

    /**
     * Interrompe e descarta a edição atual do registro.
     * Solicita confirmação ao usuário e fecha o formulário em caso afirmativo.
     *
     * @param evt Evento de clique do botão "Cancelar".
     */
    private void btnCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelarActionPerformed
        // TODO add your handling code here:
        int confirmacao = 0;
        confirmacao = JOptionPane.showConfirmDialog(rootPane, "Deseja realmente cancelar a edição?\nObs.: Os dados inseridos nesta tela serão perdidos!");
        if(confirmacao == JOptionPane.YES_OPTION){
            this.dispose();            
        }
    }//GEN-LAST:event_btnCancelarActionPerformed

    /**
     * Remove o placeholder de localização do campo de Origem.
     * @param evt Evento de foco.
     */
    private void txtOrigemFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtOrigemFocusGained
        // TODO add your handling code here:
    }//GEN-LAST:event_txtOrigemFocusGained

    /**
     * Restaura o placeholder de localização no campo de Origem.
     * @param evt Evento de foco.
     */
    private void txtOrigemFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtOrigemFocusLost
        // TODO add your handling code here:
    }//GEN-LAST:event_txtOrigemFocusLost

    /**
     * Ponto de entrada local para testar a janela de forma isolada do restante do sistema.
     * Configura o tema "Nimbus".
     *
     * @param args Argumentos de linha de comando.
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                EditarSemente dialog = new EditarSemente(new javax.swing.JFrame(), true);
                dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                    @Override
                    public void windowClosing(java.awt.event.WindowEvent e) {
                        System.exit(0);
                    }
                });
                dialog.setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCancelar;
    private javax.swing.JButton btnNovo;
    private javax.swing.JComboBox<String> cmbViabilidade;
    private javax.swing.JLabel lblCpf;
    private javax.swing.JLabel lblEmail;
    private javax.swing.JLabel lblLogin;
    private javax.swing.JLabel lblLogin1;
    private javax.swing.JLabel lblNivelAcesso;
    private javax.swing.JLabel lblNome;
    private javax.swing.JLabel lblNovoUsuario;
    private javax.swing.JPanel pnlBackground;
    private javax.swing.JPanel pnlLinhaDecorativa;
    private javax.swing.JTextField txtDataColeta;
    private javax.swing.JTextField txtEspecie;
    private javax.swing.JTextField txtNome;
    private javax.swing.JTextField txtOrigem;
    private javax.swing.JTextField txtQuantidade;
    // End of variables declaration//GEN-END:variables
}
