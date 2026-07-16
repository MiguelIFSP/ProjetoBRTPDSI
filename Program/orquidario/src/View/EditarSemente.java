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

    
     private Integer idEdicao;
     private byte[] imagemSelecionada = null;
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
            InputStream playFair = getClass().getResourceAsStream("/fonts/PlayfairDisplay-VariableFont_wght.ttf");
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
            lblEditarSemente.setFont(fonteTitulomain);
            
            lblNome.setFont(fonteLabel);
            txtNome.setFont(fonteTextField);
            
            lblEspecie.setFont(fonteLabel);
            txtEspecie.setFont(fonteTextField);
            
            lblColeta.setFont(fonteLabel);
            txtQuantidade.setFont(fonteTextField);
            
            lblViabilidade.setFont(fonteLabel);
            cmbViabilidade.setFont(fonteTextField);
            
            lblColeta.setFont(fonteLabel);
            txtDataColeta.setFont(fonteTextField);
            
            btnNovo.setFont(fonteTextField);
            btnCancelar.setFont(fonteTextField);
        } catch (Exception e) {
            System.err.println("Erro ao carregar a fonte: " + e.getMessage());
            // Se der erro, o Java continuará usando a fonte padrão do sistema
        }
    }
   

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
    /**
     * Construtor da janela modal de Editar Semente.
     * Recebe a semente selecionada na tabela e preenche os campos automaticamente.
     */
    public EditarSemente(java.awt.Frame parent, boolean modal, model.Semente semente) {
        super(parent, modal);
        initComponents();
        setLocationRelativeTo(null);
        aplicarFonteCustomizada();

        if (semente != null) {
            // 1. Guarda o ID para usarmos na hora de salvar!
            this.idEdicao = semente.getId();
            
            // 2. Preenche os campos de texto e aplica a cor dourada
            txtNome.setText(semente.getNome());
            txtNome.setForeground(new java.awt.Color(212, 175, 55));
            
            txtEspecie.setText(semente.getEspecie());
            txtEspecie.setForeground(new java.awt.Color(212, 175, 55));
            
            txtQuantidade.setText(String.valueOf(semente.getQuantidade()));
            txtQuantidade.setForeground(new java.awt.Color(212, 175, 55));
            
            // Formata a data de volta para String (DD/MM/AAAA)
            if (semente.getDataColeta() != null) {
                java.time.format.DateTimeFormatter fmt = java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy");
                txtDataColeta.setText(semente.getDataColeta().format(fmt));
                txtDataColeta.setForeground(new java.awt.Color(212, 175, 55));
            }
            
            txtOrigem.setText(semente.getOrigem());
            txtOrigem.setForeground(new java.awt.Color(212, 175, 55));
            
            cmbViabilidade.setSelectedItem(semente.getViabilidade());
            
            // 3. Carrega a foto se a semente tiver uma!
            if (semente.getFoto() != null) {
                this.imagemSelecionada = semente.getFoto(); // Guarda em memória caso ele salve sem alterar
                
                javax.swing.ImageIcon image = new javax.swing.ImageIcon(semente.getFoto());
                
                // Evita erro de tamanho 0 caso a tela ainda esteja sendo desenhada
                int w = lblFoto.getWidth() > 0 ? lblFoto.getWidth() : 237;
                int h = lblFoto.getHeight() > 0 ? lblFoto.getHeight() : 237;
                
                java.awt.Image nova = image.getImage().getScaledInstance(w, h, java.awt.Image.SCALE_SMOOTH);
                
                lblFoto.setText("");
                lblFoto.setIcon(new javax.swing.ImageIcon(nova));
            } else {
                lblFoto.setIcon(null);
                lblFoto.setText("Sem foto cadastrada");
            }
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
        lblEditarSemente = new javax.swing.JLabel();
        pnlLinhaDecorativa = new javax.swing.JPanel();
        lblNome = new javax.swing.JLabel();
        txtNome = new javax.swing.JTextField();
        lblEspecie = new javax.swing.JLabel();
        txtEspecie = new javax.swing.JTextField();
        lblQuantidade = new javax.swing.JLabel();
        txtQuantidade = new javax.swing.JTextField();
        lblViabilidade = new javax.swing.JLabel();
        cmbViabilidade = new javax.swing.JComboBox<>();
        lblColeta = new javax.swing.JLabel();
        txtDataColeta = new javax.swing.JTextField();
        btnNovo = new javax.swing.JButton();
        btnCancelar = new javax.swing.JButton();
        txtOrigem = new javax.swing.JTextField();
        lblOrigem = new javax.swing.JLabel();
        lblFoto = new javax.swing.JLabel();
        lblAlterarImagem = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(460, 316));
        setResizable(false);

        pnlBackground.setBackground(new java.awt.Color(10, 10, 10));
        pnlBackground.setForeground(new java.awt.Color(212, 175, 55));
        pnlBackground.setMinimumSize(new java.awt.Dimension(460, 316));
        pnlBackground.setPreferredSize(new java.awt.Dimension(520, 589));

        lblEditarSemente.setBackground(new java.awt.Color(10, 10, 10));
        lblEditarSemente.setForeground(new java.awt.Color(212, 175, 55));
        lblEditarSemente.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblEditarSemente.setText("Editar Semente");
        lblEditarSemente.setToolTipText("");
        lblEditarSemente.setHorizontalTextPosition(javax.swing.SwingConstants.LEFT);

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

        lblQuantidade.setBackground(new java.awt.Color(10, 10, 10));
        lblQuantidade.setForeground(new java.awt.Color(212, 175, 55));
        lblQuantidade.setText("Quantidade:");

        txtQuantidade.setBackground(new java.awt.Color(10, 10, 10));
        txtQuantidade.setForeground(new java.awt.Color(106, 78, 28));
        txtQuantidade.setText("Ex.: 10");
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

        lblViabilidade.setBackground(new java.awt.Color(10, 10, 10));
        lblViabilidade.setForeground(new java.awt.Color(212, 175, 55));
        lblViabilidade.setText("Viabilidade:");

        cmbViabilidade.setBackground(new java.awt.Color(10, 10, 10));
        cmbViabilidade.setForeground(new java.awt.Color(106, 78, 28));
        cmbViabilidade.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Alta", "Média", "Baixa" }));
        cmbViabilidade.addItemListener(this::cmbViabilidadeItemStateChanged);

        lblColeta.setBackground(new java.awt.Color(10, 10, 10));
        lblColeta.setForeground(new java.awt.Color(212, 175, 55));
        lblColeta.setText("Data de Coleta:");

        txtDataColeta.setBackground(new java.awt.Color(10, 10, 10));
        txtDataColeta.setForeground(new java.awt.Color(106, 78, 28));
        txtDataColeta.setText("Ex.: 10/02/2026");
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
                            .addGroup(pnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(lblColeta)
                                .addComponent(lblQuantidade)
                                .addComponent(lblEspecie)
                                .addComponent(lblOrigem)
                                .addComponent(lblViabilidade))
                            .addComponent(lblEditarSemente))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, pnlBackgroundLayout.createSequentialGroup()
                        .addGap(104, 104, 104)
                        .addComponent(lblNome)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(pnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(pnlBackgroundLayout.createSequentialGroup()
                                .addComponent(cmbViabilidade, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnNovo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnCancelar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(txtOrigem, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtDataColeta, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtQuantidade, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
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
                .addComponent(lblEditarSemente)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(pnlLinhaDecorativa, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(26, 26, 26)
                .addComponent(lblFoto, javax.swing.GroupLayout.PREFERRED_SIZE, 237, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblAlterarImagem)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(pnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtNome, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblNome))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtEspecie, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblEspecie))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtQuantidade, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblQuantidade))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtDataColeta, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblColeta))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtOrigem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblOrigem))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblViabilidade)
                    .addGroup(pnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(cmbViabilidade, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnNovo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnCancelar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(49, 49, 49))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pnlBackground, javax.swing.GroupLayout.PREFERRED_SIZE, 521, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlBackground, javax.swing.GroupLayout.DEFAULT_SIZE, 580, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtNomeFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtNomeFocusGained
        // Tira o place Holder e volta a cor da fonte ao normal
        if (txtNome.getText().equals("Ex.: Sementes Cattleya labiata")) {
            txtNome.setText("");
            txtNome.setForeground(new java.awt.Color(212, 175, 55));
        }
    }//GEN-LAST:event_txtNomeFocusGained

    private void txtNomeFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtNomeFocusLost
        // Adiciona novamente o Place Holder com a cor mais escura
        if (txtNome.getText().isEmpty()) {
            txtNome.setForeground(new java.awt.Color(106, 78, 28));
            txtNome.setText("Ex.: Sementes Cattleya labiata");
        }
    }//GEN-LAST:event_txtNomeFocusLost

    private void txtEspecieFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtEspecieFocusGained
        // Tira o place Holder e volta a cor da fonte ao normal
        if (txtEspecie.getText().equals("Ex.: Cattleya labiata")) {
            txtEspecie.setText("");
            txtEspecie.setForeground(new java.awt.Color(212, 175, 55));
        }
    }//GEN-LAST:event_txtEspecieFocusGained

    private void txtEspecieFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtEspecieFocusLost
        // Adiciona novamente o Place Holder com a cor mais escura
        if (txtEspecie.getText().isEmpty()) {
            txtEspecie.setForeground(new java.awt.Color(106, 78, 28));
            txtEspecie.setText("Ex.: Cattleya labiata");
        }
    }//GEN-LAST:event_txtEspecieFocusLost

    private void txtQuantidadeFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtQuantidadeFocusGained
        // Tira o place Holder e volta a cor da fonte ao normal
        if (txtQuantidade.getText().equals("Ex.: 10")) {
            txtQuantidade.setText("");
            txtQuantidade.setForeground(new java.awt.Color(212, 175, 55));
        }
    }//GEN-LAST:event_txtQuantidadeFocusGained

    private void txtQuantidadeFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtQuantidadeFocusLost
        // Adiciona novamente o Place Holder com a cor mais escura
        if (txtQuantidade.getText().isEmpty()) {
            txtQuantidade.setForeground(new java.awt.Color(106, 78, 28));
            txtQuantidade.setText("Ex.: 10");
        }
    }//GEN-LAST:event_txtQuantidadeFocusLost

    private void cmbViabilidadeItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cmbViabilidadeItemStateChanged
        if(cmbViabilidade.toString().equals("Selecione")){
            cmbViabilidade.setForeground(new java.awt.Color(106, 78, 28));
        }
        else{
            cmbViabilidade.setForeground(new java.awt.Color(212, 175, 55));
        }
    }//GEN-LAST:event_cmbViabilidadeItemStateChanged

    private void txtDataColetaFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtDataColetaFocusGained
        // Tira o place Holder e volta a cor da fonte ao normal
        if (txtDataColeta.getText().equals("Ex.: 10/02/2026")) {
            txtDataColeta.setText("");
            txtDataColeta.setForeground(new java.awt.Color(212, 175, 55));
        }
    }//GEN-LAST:event_txtDataColetaFocusGained

    private void txtDataColetaFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtDataColetaFocusLost
        // Adiciona novamente o Place Holder com a cor mais escura
        if (txtDataColeta.getText().isEmpty()) {
            txtDataColeta.setForeground(new java.awt.Color(106, 78, 28));
            txtDataColeta.setText("Ex.: 10/02/2026");
        }
    }//GEN-LAST:event_txtDataColetaFocusLost

    private void btnNovoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNovoActionPerformed
        try {
            // 1. Coleta os dados digitados
            String nome = txtNome.getText();
            String especie = txtEspecie.getText();
            String qtdStr = txtQuantidade.getText();
            String dataStr = txtDataColeta.getText();
            String origem = txtOrigem.getText();
            String viabilidade = cmbViabilidade.getSelectedItem().toString();

            // 2. Validação para evitar placeholders ou campos vazios
            if (nome.startsWith("Ex.:") || qtdStr.isEmpty() || dataStr.startsWith("Ex.:")) {
                throw new Exception("Por favor, preencha todos os dados corretamente.");
            }

            // 3. Converte a String para Número e a String para Data (LocalDate)
            Integer quantidade = Integer.parseInt(qtdStr);
            java.time.format.DateTimeFormatter formatador = java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy");
            java.time.LocalDate dataColeta = java.time.LocalDate.parse(dataStr, formatador);

            // 4. Salva no Banco de Dados (Chamando o ATUALIZAR)
            Controller.SementeController controller = new Controller.SementeController();
            
            // Passamos a variável idEdicao (que você guarda quando a tela abre) como primeiro parâmetro!
            controller.atualizarSemente(idEdicao, nome, especie, quantidade, dataColeta, origem, viabilidade, imagemSelecionada);

            javax.swing.JOptionPane.showMessageDialog(this, "Semente atualizada com sucesso no estoque!");
            this.dispose();

        } catch (NumberFormatException e) {
            javax.swing.JOptionPane.showMessageDialog(this, "A quantidade deve ser um número inteiro.", "Erro", javax.swing.JOptionPane.ERROR_MESSAGE);
        } catch (java.time.format.DateTimeParseException e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Data inválida! Use o formato DD/MM/AAAA", "Erro", javax.swing.JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, e.getMessage(), "Erro ao atualizar", javax.swing.JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnNovoActionPerformed

    private void btnCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelarActionPerformed
        // TODO add your handling code here:
        int confirmacao = 0;
        confirmacao = JOptionPane.showConfirmDialog(rootPane, "Deseja realmente cancelar o cadastro?\nObs.: Os dados inseridos nesta tela serão perdidos!");
        if(confirmacao == JOptionPane.YES_OPTION){
            this.dispose();
        }
    }//GEN-LAST:event_btnCancelarActionPerformed

    private void txtOrigemFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtOrigemFocusGained
        if (txtOrigem.getText().equals("Ex: Estufa 1")) {
            txtOrigem.setText("");
            txtOrigem.setForeground(new java.awt.Color(212, 175, 55));
        }
    }//GEN-LAST:event_txtOrigemFocusGained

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
    private javax.swing.JLabel lblAlterarImagem;
    private javax.swing.JLabel lblColeta;
    private javax.swing.JLabel lblEditarSemente;
    private javax.swing.JLabel lblEspecie;
    private javax.swing.JLabel lblFoto;
    private javax.swing.JLabel lblNome;
    private javax.swing.JLabel lblOrigem;
    private javax.swing.JLabel lblQuantidade;
    private javax.swing.JLabel lblViabilidade;
    private javax.swing.JPanel pnlBackground;
    private javax.swing.JPanel pnlLinhaDecorativa;
    private javax.swing.JTextField txtDataColeta;
    private javax.swing.JTextField txtEspecie;
    private javax.swing.JTextField txtNome;
    private javax.swing.JTextField txtOrigem;
    private javax.swing.JTextField txtQuantidade;
    // End of variables declaration//GEN-END:variables
}
