/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */
package View;

import java.awt.Font;
import java.awt.Image;
import java.io.File;
import java.io.InputStream;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileNameExtensionFilter;

/**
 * Interface gráfica modal para o registo de novas Sementes ou Plantas no sistema.
 * <p>
 * A classe {@code NovaSemente} atua como um formulário de entrada de dados, bloqueando 
 * a interação com a janela principal (comportamento modal) até que o utilizador conclua 
 * ou cancele o cadastro. A interface incorpora campos validados e lógica de "placeholders" 
 * nativa, mantendo a consistência visual com o tema escuro e detalhes em dourado do orquidário.
 * </p>
 *
 * @author bruno
 * @version 1.0
 */
public class NovaPlanta extends javax.swing.JDialog {

    /**
     * Carrega e aplica as fontes personalizadas (PlayFair Display e Montserrat) aos rótulos, 
     * botões e campos de texto do formulário.
     * <p>
     * Garante que a tipografia da janela modal seja idêntica à do restante do sistema,
     * lidando silenciosamente com eventuais falhas de carregamento através do fallback 
     * para a fonte padrão do sistema operativo.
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
            lblNovaSemente.setFont(fonteTitulomain);
            
            lblNome.setFont(fonteLabel);
            txtNome.setFont(fonteTextField);
            
            lblEspecie.setFont(fonteLabel);
            txtEspecie.setFont(fonteTextField);
            
            lblSaude.setFont(fonteLabel);
            txtSaude.setFont(fonteTextField);
            
            lblColeta.setFont(fonteLabel);
            txtDataAquisicao.setFont(fonteTextField);
            
            lblOrigem.setFont(fonteLabel);
            txtOrigem.setFont(fonteTextField);
            
            lblEstagio.setFont(fonteLabel);
            cmbEstagio.setFont(fonteTextField);
            
            btnNovo.setFont(fonteTextField);
            btnCancelar.setFont(fonteTextField);
        } catch (Exception e) {
            System.err.println("Erro ao carregar a fonte: " + e.getMessage());
            // Se der erro, o Java continuará usando a fonte padrão do sistema
        }
    }
    private byte[] imagemSelecionada = null;
    
    private void getFoto() {
        JFileChooser fc = new JFileChooser();
        FileNameExtensionFilter filtro = new FileNameExtensionFilter("Imagens", "jpg", "jpeg", "png", "gif");
        fc.setFileFilter(filtro);
        int retorno = fc.showOpenDialog(this);
        
        if (retorno == JFileChooser.APPROVE_OPTION) {
            File arquivoSelecionado = fc.getSelectedFile();
            
            if (arquivoSelecionado != null) {
                try {
                    // Extrai os bytes da imagem para salvar no banco depois
                    java.nio.file.Path path = arquivoSelecionado.toPath();
                    this.imagemSelecionada = java.nio.file.Files.readAllBytes(path);

                    // Mostra na tela (seu código original)
                    ImageIcon image = new ImageIcon(arquivoSelecionado.getAbsolutePath());
                    Image nova = image.getImage().getScaledInstance(lblFoto.getWidth(), lblFoto.getHeight(), Image.SCALE_SMOOTH);
                    lblFoto.setText("");
                    lblFoto.setIcon(new ImageIcon(nova));
                    
                    lblAlterarImagem.setText("Imagem carregada! Clique para alterar.");
                    
                } catch (Exception e) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Erro ao carregar a imagem: " + e.getMessage());
                }
            }
        }
    }
        
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(NovaPlanta.class.getName());

    /**
     * Construtor da janela modal de Nova Semente.
     * <p>
     * Inicializa os componentes gráficos gerados pelo Swing e aplica a identidade 
     * visual tipográfica da aplicação.
     * </p>
     *
     * @param parent O formulário pai (Frame) que invocou este diálogo.
     * @param modal  Se {@code true}, bloqueia a interação com outras janelas enquanto esta estiver aberta.
     */
    public NovaPlanta(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        setLocationRelativeTo(null);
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

        jLabel1 = new javax.swing.JLabel();
        pnlBackground = new javax.swing.JPanel();
        lblNovaSemente = new javax.swing.JLabel();
        pnlLinhaDecorativa = new javax.swing.JPanel();
        lblNome = new javax.swing.JLabel();
        txtNome = new javax.swing.JTextField();
        lblEspecie = new javax.swing.JLabel();
        txtEspecie = new javax.swing.JTextField();
        lblSaude = new javax.swing.JLabel();
        txtSaude = new javax.swing.JTextField();
        lblEstagio = new javax.swing.JLabel();
        cmbEstagio = new javax.swing.JComboBox<>();
        lblColeta = new javax.swing.JLabel();
        txtDataAquisicao = new javax.swing.JTextField();
        btnNovo = new javax.swing.JButton();
        btnCancelar = new javax.swing.JButton();
        txtOrigem = new javax.swing.JTextField();
        lblOrigem = new javax.swing.JLabel();
        lblFoto = new javax.swing.JLabel();
        lblAlterarImagem = new javax.swing.JLabel();

        jLabel1.setText("jLabel1");

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(460, 316));

        pnlBackground.setBackground(new java.awt.Color(10, 10, 10));
        pnlBackground.setForeground(new java.awt.Color(212, 175, 55));
        pnlBackground.setMinimumSize(new java.awt.Dimension(460, 316));
        pnlBackground.setPreferredSize(new java.awt.Dimension(520, 589));

        lblNovaSemente.setBackground(new java.awt.Color(10, 10, 10));
        lblNovaSemente.setForeground(new java.awt.Color(212, 175, 55));
        lblNovaSemente.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblNovaSemente.setText("Nova Planta");
        lblNovaSemente.setToolTipText("");
        lblNovaSemente.setHorizontalTextPosition(javax.swing.SwingConstants.LEFT);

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
        txtNome.setText("Ex.: Sementes Cattleya labiata");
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

        lblEspecie.setBackground(new java.awt.Color(10, 10, 10));
        lblEspecie.setForeground(new java.awt.Color(212, 175, 55));
        lblEspecie.setText("Espécie:");

        txtEspecie.setBackground(new java.awt.Color(10, 10, 10));
        txtEspecie.setForeground(new java.awt.Color(106, 78, 28));
        txtEspecie.setText("Ex.: Cattleya labiata");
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

        lblSaude.setBackground(new java.awt.Color(10, 10, 10));
        lblSaude.setForeground(new java.awt.Color(212, 175, 55));
        lblSaude.setText("Saúde");

        txtSaude.setBackground(new java.awt.Color(10, 10, 10));
        txtSaude.setForeground(new java.awt.Color(106, 78, 28));
        txtSaude.setText("Ex.: 10");
        txtSaude.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(212, 175, 55), 1, true));
        txtSaude.setMinimumSize(new java.awt.Dimension(64, 26));
        txtSaude.setPreferredSize(new java.awt.Dimension(70, 26));
        txtSaude.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txtSaudeFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                txtSaudeFocusLost(evt);
            }
        });

        lblEstagio.setBackground(new java.awt.Color(10, 10, 10));
        lblEstagio.setForeground(new java.awt.Color(212, 175, 55));
        lblEstagio.setText("Estágio");

        cmbEstagio.setBackground(new java.awt.Color(10, 10, 10));
        cmbEstagio.setForeground(new java.awt.Color(106, 78, 28));
        cmbEstagio.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Muda", "Jovem", "Pré-floração", "Adulta" }));
        cmbEstagio.addItemListener(this::cmbEstagioItemStateChanged);

        lblColeta.setBackground(new java.awt.Color(10, 10, 10));
        lblColeta.setForeground(new java.awt.Color(212, 175, 55));
        lblColeta.setText("Data de Aquisição:");

        txtDataAquisicao.setBackground(new java.awt.Color(10, 10, 10));
        txtDataAquisicao.setForeground(new java.awt.Color(106, 78, 28));
        txtDataAquisicao.setText("Ex.: 10/02/2026");
        txtDataAquisicao.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(212, 175, 55), 1, true));
        txtDataAquisicao.setMinimumSize(new java.awt.Dimension(64, 26));
        txtDataAquisicao.setPreferredSize(new java.awt.Dimension(70, 26));
        txtDataAquisicao.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txtDataAquisicaoFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                txtDataAquisicaoFocusLost(evt);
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
        txtOrigem.setText("Ex: Estufa 1");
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

        lblOrigem.setBackground(new java.awt.Color(10, 10, 10));
        lblOrigem.setForeground(new java.awt.Color(212, 175, 55));
        lblOrigem.setText("Origem:");

        lblFoto.setBackground(new java.awt.Color(10, 10, 10));
        lblFoto.setForeground(new java.awt.Color(212, 175, 55));
        lblFoto.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblFoto.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(212, 175, 55), 1, true));
        lblFoto.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        lblFoto.setPreferredSize(new java.awt.Dimension(237, 2));
        lblFoto.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblFotoMouseClicked(evt);
            }
        });

        lblAlterarImagem.setBackground(new java.awt.Color(10, 10, 10));
        lblAlterarImagem.setForeground(new java.awt.Color(212, 175, 55));
        lblAlterarImagem.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblAlterarImagem.setText("Clique no campo acima para adicionar ou alterar a foto");

        javax.swing.GroupLayout pnlBackgroundLayout = new javax.swing.GroupLayout(pnlBackground);
        pnlBackground.setLayout(pnlBackgroundLayout);
        pnlBackgroundLayout.setHorizontalGroup(
            pnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlBackgroundLayout.createSequentialGroup()
                .addGroup(pnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, pnlBackgroundLayout.createSequentialGroup()
                        .addGap(34, 34, 34)
                        .addGroup(pnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(pnlLinhaDecorativa, javax.swing.GroupLayout.PREFERRED_SIZE, 76, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblNovaSemente))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, pnlBackgroundLayout.createSequentialGroup()
                        .addGroup(pnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlBackgroundLayout.createSequentialGroup()
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGroup(pnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblEspecie, javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(lblSaude, javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(lblOrigem, javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(lblEstagio, javax.swing.GroupLayout.Alignment.TRAILING))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED))
                            .addGroup(pnlBackgroundLayout.createSequentialGroup()
                                .addGap(42, 42, 42)
                                .addGroup(pnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(lblColeta)
                                    .addComponent(lblNome))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                        .addGroup(pnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(pnlBackgroundLayout.createSequentialGroup()
                                .addComponent(cmbEstagio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnNovo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnCancelar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(txtOrigem, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtDataAquisicao, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtSaude, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtEspecie, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(pnlBackgroundLayout.createSequentialGroup()
                                .addGroup(pnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblAlterarImagem, javax.swing.GroupLayout.PREFERRED_SIZE, 313, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtNome, javax.swing.GroupLayout.PREFERRED_SIZE, 313, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lblFoto, javax.swing.GroupLayout.PREFERRED_SIZE, 313, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(0, 0, Short.MAX_VALUE)))))
                .addGap(133, 133, 133))
        );
        pnlBackgroundLayout.setVerticalGroup(
            pnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlBackgroundLayout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(lblNovaSemente)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(pnlLinhaDecorativa, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(26, 26, 26)
                .addComponent(lblFoto, javax.swing.GroupLayout.PREFERRED_SIZE, 237, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblAlterarImagem)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED, 20, Short.MAX_VALUE)
                .addGroup(pnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtNome, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblNome))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtEspecie, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblEspecie))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtSaude, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblSaude))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtDataAquisicao, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblColeta))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtOrigem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblOrigem))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lblEstagio)
                        .addComponent(cmbEstagio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(btnNovo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnCancelar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(49, 49, 49))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlBackground, javax.swing.GroupLayout.DEFAULT_SIZE, 540, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlBackground, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /**
     * Manipula o evento de ganho de foco do campo Nome.
     * Remove o texto de dica (placeholder) "Ex.: Sementes Cattleya labiata" e altera 
     * a cor da fonte para dourado para a entrada de dados.
     *
     * @param evt Evento de foco disparado pelo componente.
     */
    private void txtNomeFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtNomeFocusGained
        // Tira o place Holder e volta a cor da fonte ao normal
        if (txtNome.getText().equals("Ex.: Sementes Cattleya labiata")) {
            txtNome.setText("");
            txtNome.setForeground(new java.awt.Color(212, 175, 55));
        }
    }//GEN-LAST:event_txtNomeFocusGained

    /**
     * Manipula o evento de perda de foco do campo Nome.
     * Restaura o placeholder e escurece a cor da fonte caso o campo seja deixado vazio.
     *
     * @param evt Evento de foco disparado pelo componente.
     */
    private void txtNomeFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtNomeFocusLost
        // Adiciona novamente o Place Holder com a cor mais escura
        if (txtNome.getText().isEmpty()) {
            txtNome.setForeground(new java.awt.Color(106, 78, 28));
            txtNome.setText("Ex.: Sementes Cattleya labiata");
        }
    }//GEN-LAST:event_txtNomeFocusLost

    /**
     * Manipula o evento de ganho de foco do campo Espécie.
     * Remove o placeholder "Ex.: Cattleya labiata" e define a cor ativa.
     *
     * @param evt Evento de foco.
     */
    private void txtEspecieFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtEspecieFocusGained
        // Tira o place Holder e volta a cor da fonte ao normal
        if (txtEspecie.getText().equals("Ex.: Cattleya labiata")) {
            txtEspecie.setText("");
            txtEspecie.setForeground(new java.awt.Color(212, 175, 55));
        }
    }//GEN-LAST:event_txtEspecieFocusGained

    /**
     * Manipula o evento de perda de foco do campo Espécie.
     * Restaura o placeholder se nenhum dado for preenchido.
     *
     * @param evt Evento de foco.
     */
    private void txtEspecieFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtEspecieFocusLost
        // Adiciona novamente o Place Holder com a cor mais escura
        if (txtEspecie.getText().isEmpty()) {
            txtEspecie.setForeground(new java.awt.Color(106, 78, 28));
            txtEspecie.setText("Ex.: Cattleya labiata");
        }
    }//GEN-LAST:event_txtEspecieFocusLost

    /**
     * Manipula o evento de ganho de foco do campo Quantidade.
     * Remove o placeholder numérico "Ex.: 10".
     *
     * @param evt Evento de foco.
     */
    private void txtSaudeFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtSaudeFocusGained
       if (txtSaude.getText().equals("Ex.: Saudável")) {
            txtSaude.setText("");
            txtSaude.setForeground(new java.awt.Color(212, 175, 55));
        }
    }//GEN-LAST:event_txtSaudeFocusGained

    /**
     * Manipula o evento de perda de foco do campo Quantidade.
     * Restaura o placeholder numérico caso o campo fique vazio.
     *
     * @param evt Evento de foco.
     */
    private void txtSaudeFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtSaudeFocusLost
       if (txtSaude.getText().isEmpty()) {
            txtSaude.setForeground(new java.awt.Color(106, 78, 28));
            txtSaude.setText("Ex.: Saudável");
        }
    }//GEN-LAST:event_txtSaudeFocusLost

    /**
     * Altera visualmente a combobox de Viabilidade quando uma nova opção é selecionada.
     * <p>
     * Se a opção padrão ("Selecione") estiver ativa, a cor permanece escura. Caso o utilizador 
     * escolha "Alta", "Média" ou "Baixa", a fonte assume a cor dourada de destaque.
     * </p>
     *
     * @param evt Evento de mudança de estado do item.
     */
    private void cmbEstagioItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cmbEstagioItemStateChanged
        if(cmbEstagio.toString().equals("Selecione")){
            cmbEstagio.setForeground(new java.awt.Color(106, 78, 28));
        }
        else{
            cmbEstagio.setForeground(new java.awt.Color(212, 175, 55));
        }
    }//GEN-LAST:event_cmbEstagioItemStateChanged

    /**
     * Manipula o evento de ganho de foco do campo Data de Coleta.
     * Remove o placeholder de formatação de data ("Ex.: 10/02/2026").
     *
     * @param evt Evento de foco.
     */
    private void txtDataAquisicaoFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtDataAquisicaoFocusGained
       if (txtDataAquisicao.getText().equals("Ex.: 10/02/2026")) {
            txtDataAquisicao.setText("");
            txtDataAquisicao.setForeground(new java.awt.Color(212, 175, 55));
        }
    }//GEN-LAST:event_txtDataAquisicaoFocusGained

    /**
     * Manipula o evento de perda de foco do campo Data de Coleta.
     * Restaura o placeholder de formatação caso não haja preenchimento.
     *
     * @param evt Evento de foco.
     */
    private void txtDataAquisicaoFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtDataAquisicaoFocusLost
        if (txtDataAquisicao.getText().isEmpty()) {
            txtDataAquisicao.setForeground(new java.awt.Color(106, 78, 28));
            txtDataAquisicao.setText("Ex.: 10/02/2026");
        }
    }//GEN-LAST:event_txtDataAquisicaoFocusLost

    /**
     * Executa a rotina de validação e salvamento de uma nova semente.
     * <p>
     * O método extrai os textos dos campos, verifica se não são placeholders vazios, e
     * realiza as conversões necessárias (String para Integer na quantidade e formatação de Data).
     * Em seguida, envia os dados para o {@link Controller.SementeController}. Trata exceções
     * de formatação de números e datas exibindo mensagens amigáveis de erro.
     * </p>
     *
     * @param evt Evento de clique do botão "Salvar".
     */
    private void btnNovoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNovoActionPerformed
     try {
            // 1. Coleta os dados digitados
            String nome = txtNome.getText();
            String especie = txtEspecie.getText();
            String saude = txtSaude.getText();
            String dataStr = txtDataAquisicao.getText();
            String origem = txtOrigem.getText();
            String estagio = cmbEstagio.getSelectedItem().toString();

            // 2. Validação para evitar placeholders ou campos obrigatórios vazios
            if (nome.startsWith("Ex.:") || especie.startsWith("Ex.:") || dataStr.startsWith("Ex.:")) {
                throw new Exception("Por favor, preencha os dados reais e remova os exemplos (Ex.:).");
            }
            if (estagio.equals("Selecione")) {
                throw new Exception("Por favor, selecione um Estágio de Desenvolvimento.");
            }

            // Limpa placeholders dos campos opcionais
            if (saude.startsWith("Ex.:")) saude = "";
            if (origem.startsWith("Ex.:")) origem = "";

            // 3. Converte a String para Data (LocalDate)
            java.time.format.DateTimeFormatter formatador = java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy");
            java.time.LocalDate dataAquisicao = java.time.LocalDate.parse(dataStr, formatador);

            // 4. Salva no Banco de Dados via PlantaController
            Controller.PlantasController controller = new Controller.PlantasController();
            controller.cadastrarPlanta(nome, especie, dataAquisicao, origem, estagio, saude, imagemSelecionada);

            javax.swing.JOptionPane.showMessageDialog(this, "Planta cadastrada com sucesso no estoque!");
            this.dispose();

        } catch (java.time.format.DateTimeParseException e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Data inválida! Use o formato DD/MM/AAAA", "Erro", javax.swing.JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, e.getMessage(), "Erro ao cadastrar", javax.swing.JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnNovoActionPerformed

    /**
     * Interrompe a operação de registo solicitando uma confirmação de segurança.
     * Caso o utilizador aceite, a janela é descartada e nenhum dado é salvo.
     *
     * @param evt Evento de clique do botão "Cancelar".
     */
    private void btnCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelarActionPerformed
        // TODO add your handling code here:
        int confirmacao = 0;
        confirmacao = JOptionPane.showConfirmDialog(rootPane, "Deseja realmente cancelar o cadastro?\nObs.: Os dados inseridos nesta tela serão perdidos!");
        if(confirmacao == JOptionPane.YES_OPTION){
            this.dispose();            
        }
    }//GEN-LAST:event_btnCancelarActionPerformed

    /**
     * Manipula o evento de ganho de foco do campo Origem.
     * Remove o placeholder de localização ("Ex: Estufa 1").
     *
     * @param evt Evento de foco.
     */
    private void txtOrigemFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtOrigemFocusGained
        if (txtOrigem.getText().equals("Ex: Estufa 1")) {
            txtOrigem.setText("");
            txtOrigem.setForeground(new java.awt.Color(212, 175, 55));
        }
    }//GEN-LAST:event_txtOrigemFocusGained

    /**
     * Manipula o evento de perda de foco do campo Origem.
     * Restaura o placeholder de localização.
     *
     * @param evt Evento de foco.
     */
    private void txtOrigemFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtOrigemFocusLost
        if (txtOrigem.getText().isEmpty()) {
            txtOrigem.setForeground(new java.awt.Color(106, 78, 28));
            txtOrigem.setText("Ex: Estufa 1");
        }
    }//GEN-LAST:event_txtOrigemFocusLost

    private void lblFotoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblFotoMouseClicked
        getFoto();   
    }//GEN-LAST:event_lblFotoMouseClicked

    
    /**
     * Método principal para instanciar e testar a janela de forma independente.
     * Configura o Look and Feel Nimbus.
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
                NovaPlanta dialog = new NovaPlanta(new javax.swing.JFrame(), true);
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
    private javax.swing.JComboBox<String> cmbEstagio;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel lblAlterarImagem;
    private javax.swing.JLabel lblColeta;
    private javax.swing.JLabel lblEspecie;
    private javax.swing.JLabel lblEstagio;
    private javax.swing.JLabel lblFoto;
    private javax.swing.JLabel lblNome;
    private javax.swing.JLabel lblNovaSemente;
    private javax.swing.JLabel lblOrigem;
    private javax.swing.JLabel lblSaude;
    private javax.swing.JPanel pnlBackground;
    private javax.swing.JPanel pnlLinhaDecorativa;
    private javax.swing.JTextField txtDataAquisicao;
    private javax.swing.JTextField txtEspecie;
    private javax.swing.JTextField txtNome;
    private javax.swing.JTextField txtOrigem;
    private javax.swing.JTextField txtSaude;
    // End of variables declaration//GEN-END:variables
}
