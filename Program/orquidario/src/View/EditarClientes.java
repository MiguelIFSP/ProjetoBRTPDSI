/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */
package View;

import java.awt.Font;
import java.io.InputStream;
import javax.swing.JOptionPane;

/**
 * Interface gráfica modal para a edição de Usuários do Sistema de Gestão.
 * <p>
 * A classe {@code EditarUsuario} compõe o módulo de segurança da aplicação. 
 * Ela é responsável por carregar os dados de um usuário existente (nome, CPF, login, 
 * e-mail e nível de acesso) e permitir sua atualização segura através do 
 * {@link Controller.UsuarioController}. Mantém a consistência visual aplicando 
 * o tema escuro com detalhes em dourado.
 * </p>
 *
 * @author bruno
 * @version 1.0
 */
public class EditarClientes extends javax.swing.JDialog {

    /**
     * Carrega e aplica as fontes tipográficas customizadas (PlayFair Display e Montserrat).
     * <p>
     * Garante que os rótulos, campos de texto e botões desta janela modal 
     * utilizem a identidade visual oficial do orquidário, realizando o fallback 
     * automático para a fonte do sistema em caso de erro de leitura dos arquivos.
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
            lblNovoCliente.setFont(fonteTitulomain);
            
            lblNome.setFont(fonteLabel);
            txtNome.setFont(fonteTextField);
            
            lblCpf.setFont(fonteLabel);
            txtCpf.setFont(fonteTextField);
            
            lblEmail.setFont(fonteLabel);
            txtEmail.setFont(fonteTextField);
                      
            lblLogin.setFont(fonteLabel);
            txtLogin.setFont(fonteTextField);
            
            lblEndereco.setFont(fonteLabel);
            txtEndereco.setFont(fonteTextField);
            
            btnNovo.setFont(fonteTextField);
            btnCancelar.setFont(fonteTextField);
        } catch (Exception e) {
            System.err.println("Erro ao carregar a fonte: " + e.getMessage());
            // Se der erro, o Java continuará usando a fonte padrão do sistema
        }
    }
   
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(EditarClientes.class.getName());
    
    // Variável para guardar o ID do usuário que estamos editando
    /**
     * Identificador único (ID) do usuário que está sendo alterado no banco de dados.
     */
    private Integer idClienteEdicao;

    // NOVO CONSTRUTOR: Recebe o usuário e preenche os campos
    /**
     * Construtor principal da tela de edição de Usuários.
     * <p>
     * Este construtor é inicializado passando o objeto do usuário selecionado na tabela. 
     * Ele guarda o ID do usuário em memória, preenche todos os campos de texto com os 
     * dados atuais e ajusta a caixa de seleção para refletir o nível de acesso correto 
     * (Administrador ou Operador). Também altera a cor da fonte para dourado, indicando 
     * que os campos já possuem dados preenchidos e não texto de dica (placeholder). O campo 
     * de senha é intencionalmente limpo por questões de segurança.
     * </p>
     *
     * @param parent  O formulário pai (Frame) que invocou a janela.
     * @param modal   Se {@code true}, suspende a interação com a tela principal.
     * @param Cliente O objeto {@link model.Usuario} contendo as informações recuperadas do banco.
     */
    public EditarClientes(java.awt.Frame parent, boolean modal, model.Cliente cliente) {
        super(parent, modal);
        initComponents();
        aplicarFonteCustomizada();

        if (cliente != null) {
            this.idClienteEdicao = cliente.getId();
            
            // Preenche os campos e muda a cor (tirando o efeito de placeholder)
            txtNome.setText(cliente.getNome());
            txtNome.setForeground(new java.awt.Color(212, 175, 55));
            
            txtCpf.setText(cliente.getCpf());
            txtCpf.setForeground(new java.awt.Color(212, 175, 55));
            
            txtEmail.setText(cliente.getEndereco()); 
            txtEmail.setForeground(new java.awt.Color(212, 175, 55));
            
            txtLogin.setText(cliente.getTelefone());
            txtLogin.setForeground(new java.awt.Color(212, 175, 55));
            
        }
    }

    /**
     * Construtor secundário padrão gerado pelo GUI Builder.
     *
     * @param parent O formulário pai.
     * @param modal  Estado de modalidade.
     */
    public EditarClientes(java.awt.Frame parent, boolean modal) {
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
        lblNovoCliente = new javax.swing.JLabel();
        pnlLinhaDecorativa = new javax.swing.JPanel();
        lblNome = new javax.swing.JLabel();
        txtNome = new javax.swing.JTextField();
        lblCpf = new javax.swing.JLabel();
        txtCpf = new javax.swing.JTextField();
        lblEmail = new javax.swing.JLabel();
        txtEmail = new javax.swing.JTextField();
        lblNivelAcesso = new javax.swing.JLabel();
        lblLogin = new javax.swing.JLabel();
        txtLogin = new javax.swing.JTextField();
        lblEndereco = new javax.swing.JLabel();
        btnNovo = new javax.swing.JButton();
        btnCancelar = new javax.swing.JButton();
        txtEndereco = new javax.swing.JTextField();
        lblTelefone = new javax.swing.JLabel();
        txtTelefone = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(460, 316));

        pnlBackground.setBackground(new java.awt.Color(10, 10, 10));
        pnlBackground.setForeground(new java.awt.Color(212, 175, 55));
        pnlBackground.setMinimumSize(new java.awt.Dimension(460, 316));

        lblNovoCliente.setBackground(new java.awt.Color(10, 10, 10));
        lblNovoCliente.setForeground(new java.awt.Color(212, 175, 55));
        lblNovoCliente.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblNovoCliente.setText("Editar cliente");
        lblNovoCliente.setToolTipText("");
        lblNovoCliente.setHorizontalTextPosition(javax.swing.SwingConstants.LEFT);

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
        txtNome.setText("Ex.: João da Silva");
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
        lblCpf.setText("CPF:");

        txtCpf.setBackground(new java.awt.Color(10, 10, 10));
        txtCpf.setForeground(new java.awt.Color(106, 78, 28));
        txtCpf.setText("Ex.: 12312312312");
        txtCpf.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(212, 175, 55), 1, true));
        txtCpf.setMinimumSize(new java.awt.Dimension(64, 26));
        txtCpf.setPreferredSize(new java.awt.Dimension(70, 26));
        txtCpf.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txtCpfFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                txtCpfFocusLost(evt);
            }
        });

        lblEmail.setBackground(new java.awt.Color(10, 10, 10));
        lblEmail.setForeground(new java.awt.Color(212, 175, 55));
        lblEmail.setText("E-mail:");

        txtEmail.setBackground(new java.awt.Color(10, 10, 10));
        txtEmail.setForeground(new java.awt.Color(106, 78, 28));
        txtEmail.setText("Ex.: joao.silva@dominio.com");
        txtEmail.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(212, 175, 55), 1, true));
        txtEmail.setMinimumSize(new java.awt.Dimension(64, 26));
        txtEmail.setPreferredSize(new java.awt.Dimension(70, 26));
        txtEmail.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txtEmailFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                txtEmailFocusLost(evt);
            }
        });

        lblNivelAcesso.setBackground(new java.awt.Color(10, 10, 10));
        lblNivelAcesso.setForeground(new java.awt.Color(212, 175, 55));

        lblLogin.setBackground(new java.awt.Color(10, 10, 10));
        lblLogin.setForeground(new java.awt.Color(212, 175, 55));
        lblLogin.setText("Nome de Login:");

        txtLogin.setBackground(new java.awt.Color(10, 10, 10));
        txtLogin.setForeground(new java.awt.Color(106, 78, 28));
        txtLogin.setText("Ex.: joao.silva");
        txtLogin.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(212, 175, 55), 1, true));
        txtLogin.setMinimumSize(new java.awt.Dimension(64, 26));
        txtLogin.setPreferredSize(new java.awt.Dimension(70, 26));
        txtLogin.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txtLoginFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                txtLoginFocusLost(evt);
            }
        });

        lblEndereco.setBackground(new java.awt.Color(10, 10, 10));
        lblEndereco.setForeground(new java.awt.Color(212, 175, 55));
        lblEndereco.setText("Endereco:");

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

        txtEndereco.setBackground(new java.awt.Color(10, 10, 10));
        txtEndereco.setForeground(new java.awt.Color(106, 78, 28));
        txtEndereco.setText("Ex.: Avenida São Roque");
        txtEndereco.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(212, 175, 55), 1, true));
        txtEndereco.setMinimumSize(new java.awt.Dimension(64, 26));
        txtEndereco.setPreferredSize(new java.awt.Dimension(70, 26));
        txtEndereco.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txtEnderecoFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                txtEnderecoFocusLost(evt);
            }
        });

        lblTelefone.setBackground(new java.awt.Color(10, 10, 10));
        lblTelefone.setForeground(new java.awt.Color(212, 175, 55));
        lblTelefone.setText("Telefone:");

        txtTelefone.setBackground(new java.awt.Color(10, 10, 10));
        txtTelefone.setForeground(new java.awt.Color(106, 78, 28));
        txtTelefone.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(212, 175, 55), 1, true));
        txtTelefone.setMinimumSize(new java.awt.Dimension(64, 26));
        txtTelefone.setPreferredSize(new java.awt.Dimension(70, 26));
        txtTelefone.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txtTelefoneFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                txtTelefoneFocusLost(evt);
            }
        });

        javax.swing.GroupLayout pnlBackgroundLayout = new javax.swing.GroupLayout(pnlBackground);
        pnlBackground.setLayout(pnlBackgroundLayout);
        pnlBackgroundLayout.setHorizontalGroup(
            pnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlBackgroundLayout.createSequentialGroup()
                .addGroup(pnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(pnlBackgroundLayout.createSequentialGroup()
                        .addComponent(lblTelefone)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtTelefone, javax.swing.GroupLayout.PREFERRED_SIZE, 285, javax.swing.GroupLayout.PREFERRED_SIZE))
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
                                    .addComponent(lblNovoCliente)
                                    .addComponent(pnlLinhaDecorativa, javax.swing.GroupLayout.PREFERRED_SIZE, 76, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGroup(pnlBackgroundLayout.createSequentialGroup()
                            .addGap(16, 16, 16)
                            .addGroup(pnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addGroup(pnlBackgroundLayout.createSequentialGroup()
                                    .addComponent(lblLogin)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(txtLogin, javax.swing.GroupLayout.PREFERRED_SIZE, 285, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(pnlBackgroundLayout.createSequentialGroup()
                                    .addComponent(lblCpf)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(txtCpf, javax.swing.GroupLayout.PREFERRED_SIZE, 285, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(pnlBackgroundLayout.createSequentialGroup()
                                    .addGroup(pnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addComponent(lblEmail)
                                        .addComponent(lblNivelAcesso))
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(txtEmail, javax.swing.GroupLayout.PREFERRED_SIZE, 285, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(pnlBackgroundLayout.createSequentialGroup()
                                    .addComponent(btnNovo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(btnCancelar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(pnlBackgroundLayout.createSequentialGroup()
                                    .addComponent(lblEndereco)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(txtEndereco, javax.swing.GroupLayout.PREFERRED_SIZE, 285, javax.swing.GroupLayout.PREFERRED_SIZE))))))
                .addContainerGap(68, Short.MAX_VALUE))
        );
        pnlBackgroundLayout.setVerticalGroup(
            pnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlBackgroundLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblNovoCliente)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(pnlLinhaDecorativa, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(23, 23, 23)
                .addGroup(pnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtNome, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblNome))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtCpf, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblCpf))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtEmail, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblEmail))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblNivelAcesso)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtLogin, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblLogin))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtEndereco, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblEndereco))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtTelefone, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblTelefone))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 10, Short.MAX_VALUE)
                .addGroup(pnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnCancelar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnNovo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(16, 16, 16))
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
     * Interrompe o processo de edição, fecha a janela e descarta as informações não salvas.
     * Requer confirmação através de uma caixa de diálogo antes de fechar.
     *
     * @param evt Evento de clique do botão "Cancelar".
     */
    private void btnCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelarActionPerformed
        // TODO add your handling code here:
        int confirmacao = 0;
        confirmacao = JOptionPane.showConfirmDialog(rootPane, "Deseja realmente cancelar a alteração do cadastro?\nObs.: Os dados inseridos nesta tela serão perdidos!");
        if(confirmacao == JOptionPane.YES_OPTION){
            this.dispose();
        }
    }//GEN-LAST:event_btnCancelarActionPerformed

    /**
     * Processa a validação e atualização do usuário no banco de dados.
     * <p>
     * Este método extrai as modificações feitas pelo administrador, converte o índice 
     * da ComboBox de volta para o Enum {@link model.NivelAcesso} e impede que textos de 
     * placeholders ou dados em branco sejam enviados. Uma vez validados, despacha a 
     * requisição de UPDATE para o {@link Controller.UsuarioController} através da 
     * referência do {@code idUsuarioEdicao}.
     * </p>
     *
     * @param evt Evento de ação disparado pelo botão "Salvar".
     */
    private void btnNovoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNovoActionPerformed
        try {
            // 1. Coleta os dados da tela
            String nome = txtNome.getText();
            String cpf = txtCpf.getText();
            String email = txtCpf.getText();
            String telefone = txtTelefone.getText();
            String endereco = txtEndereco.getText();

            // 2. Validações básicas
            if (nome.startsWith("Ex.:") || cpf.startsWith("Ex.:") || email.startsWith("Ex.:") ||endereco.startsWith("Ex.:") || telefone.startsWith("Ex.:")) {
                throw new Exception("Por favor, preencha todos os campos corretamente.");
            }

            // 3. Manda o Controller atualizar no banco
            Controller.ClienteController controller = new Controller.ClienteController();
            controller.atualizarCliente(idClienteEdicao, nome, cpf, email, telefone, endereco);

            javax.swing.JOptionPane.showMessageDialog(this, "Usuário atualizado com sucesso no banco de dados!");
            this.dispose(); // Fecha a tela de edição

        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, e.getMessage(), "Erro ao salvar", javax.swing.JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnNovoActionPerformed

    /**
     * Manipula o evento de perda de foco do campo de Login.
     * @param evt Evento de foco.
     */
    private void txtLoginFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtLoginFocusLost
        // Adiciona novamente o Place Holder com a cor mais escura
        if (txtLogin.getText().isEmpty()) {
            txtLogin.setForeground(new java.awt.Color(106, 78, 28));
            txtLogin.setText("Ex.: joao.silva");
        }
    }//GEN-LAST:event_txtLoginFocusLost

    /**
     * Manipula o evento de ganho de foco do campo de Login.
     * @param evt Evento de foco.
     */
    private void txtLoginFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtLoginFocusGained
        // Tira o place Holder e volta a cor da fonte ao normal
        if (txtLogin.getText().equals("Ex.: joao.silva")) {
            txtLogin.setText("");
            txtLogin.setForeground(new java.awt.Color(212, 175, 55));
        }
    }//GEN-LAST:event_txtLoginFocusGained

    /**
     * Manipula o evento de perda de foco do campo E-mail.
     * @param evt Evento de foco.
     */
    private void txtEmailFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtEmailFocusLost
        // Adiciona novamente o Place Holder com a cor mais escura
        if (txtEmail.getText().isEmpty()) {
            txtEmail.setForeground(new java.awt.Color(106, 78, 28));
            txtEmail.setText("Ex.: joao.silva@dominio.com");
        }
    }//GEN-LAST:event_txtEmailFocusLost

    /**
     * Manipula o evento de ganho de foco do campo E-mail.
     * @param evt Evento de foco.
     */
    private void txtEmailFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtEmailFocusGained
        // Tira o place Holder e volta a cor da fonte ao normal
        if (txtEmail.getText().equals("Ex.: joao.silva@dominio.com")) {
            txtEmail.setText("");
            txtEmail.setForeground(new java.awt.Color(212, 175, 55));
        }
    }//GEN-LAST:event_txtEmailFocusGained

    /**
     * Manipula o evento de perda de foco do campo CPF.
     * @param evt Evento de foco.
     */
    private void txtCpfFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtCpfFocusLost
        // Adiciona novamente o Place Holder com a cor mais escura
        if (txtCpf.getText().isEmpty()) {
            txtCpf.setForeground(new java.awt.Color(106, 78, 28));
            txtCpf.setText("Ex.: 12312312312");
        }
    }//GEN-LAST:event_txtCpfFocusLost

    /**
     * Manipula o evento de ganho de foco do campo CPF.
     * @param evt Evento de foco.
     */
    private void txtCpfFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtCpfFocusGained
        // Tira o place Holder e volta a cor da fonte ao normal
        if (txtCpf.getText().equals("Ex.: 12312312312")) {
            txtCpf.setText("");
            txtCpf.setForeground(new java.awt.Color(212, 175, 55));
        }
    }//GEN-LAST:event_txtCpfFocusGained

    /**
     * Manipula o evento de perda de foco do campo Nome, restaurando o placeholder se vazio.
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
     * Manipula o evento de ganho de foco do campo Nome, removendo o texto de placeholder.
     * @param evt Evento de foco.
     */
    private void txtNomeFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtNomeFocusGained
        // Tira o place Holder e volta a cor da fonte ao normal
        if (txtNome.getText().equals("Ex.: João da Silva")) {
            txtNome.setText("");
            txtNome.setForeground(new java.awt.Color(212, 175, 55));
        }
    }//GEN-LAST:event_txtNomeFocusGained

    private void txtEnderecoFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtEnderecoFocusGained
        // TODO add your handling code here:
    }//GEN-LAST:event_txtEnderecoFocusGained

    private void txtEnderecoFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtEnderecoFocusLost
        // TODO add your handling code here:
    }//GEN-LAST:event_txtEnderecoFocusLost

    private void txtTelefoneFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtTelefoneFocusGained
        // TODO add your handling code here:
    }//GEN-LAST:event_txtTelefoneFocusGained

    private void txtTelefoneFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtTelefoneFocusLost
        // TODO add your handling code here:
    }//GEN-LAST:event_txtTelefoneFocusLost

    /**
     * Método principal para executar a tela de edição de forma avulsa para testes visuais.
     * Configura o tema "Nimbus".
     *
     * @param args Argumentos da linha de comando.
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
                EditarClientes dialog = new EditarClientes(new javax.swing.JFrame(), true);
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
    private javax.swing.JLabel lblCpf;
    private javax.swing.JLabel lblEmail;
    private javax.swing.JLabel lblEndereco;
    private javax.swing.JLabel lblLogin;
    private javax.swing.JLabel lblNivelAcesso;
    private javax.swing.JLabel lblNome;
    private javax.swing.JLabel lblNovoCliente;
    private javax.swing.JLabel lblTelefone;
    private javax.swing.JPanel pnlBackground;
    private javax.swing.JPanel pnlLinhaDecorativa;
    private javax.swing.JTextField txtCpf;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JTextField txtEndereco;
    private javax.swing.JTextField txtLogin;
    private javax.swing.JTextField txtNome;
    private javax.swing.JTextField txtTelefone;
    // End of variables declaration//GEN-END:variables
}
