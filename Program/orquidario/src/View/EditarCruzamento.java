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
 * Interface gráfica modal para a edição de Cruzamentos botânicos já registrados.
 * <p>
 * A classe {@code EditarCruzamento} permite a alteração de dados de uma hibridação 
 * existente. Ela recupera as informações originais do cruzamento, preenche os campos 
 * automaticamente e disponibiliza a atualização das plantas matrizes, viabilidades 
 * e observações através do {@link Controller.CruzamentoController}.
 * </p>
 *
 * @author bruno
 * @version 1.0
 */
public class EditarCruzamento extends javax.swing.JDialog {

    /**
     * Carrega e aplica as fontes personalizadas (PlayFair Display e Montserrat) aos 
     * componentes da interface de edição.
     * <p>
     * Mantém a identidade visual luxuosa do sistema (tema escuro e dourado), garantindo 
     * que títulos e rótulos sigam o padrão tipográfico estabelecido no protótipo.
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
            lblNovoCruzamento.setFont(fonteTitulomain);
            
            lblNome1.setFont(fonteLabel);
            
            
            lblEspecie1.setFont(fonteLabel);
            txtEspecie1.setFont(fonteTextField);
            
            lblViabilidade1.setFont(fonteLabel);
            
            
            
            
            lblObservacao1.setFont(fonteLabel);
            txtAreaObservacao1.setFont(fonteTextField);
            
            lblNome2.setFont(fonteLabel);
            
            
            lblEspecie2.setFont(fonteLabel);
            txtEspecie2.setFont(fonteTextField);
            
            lblViabilidade2.setFont(fonteLabel);
           
            lblObservacao2.setFont(fonteLabel);
            txtAreaObservacao2.setFont(fonteTextField);
            
            
            btnSalvar.setFont(fonteTextField);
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
        int retorno = fc.showOpenDialog(null);
        if (retorno == JFileChooser.APPROVE_OPTION) {
            File arquivoSelecionado = fc.getSelectedFile();
            
            if (arquivoSelecionado != null) {
               
                ImageIcon image = new ImageIcon(arquivoSelecionado.getAbsolutePath());
 
                Image nova = image.getImage().getScaledInstance(
                        lblFoto1.getWidth(), 
                        lblFoto1.getHeight(), 
                        Image.SCALE_SMOOTH
                );
                
                image = new ImageIcon(nova);            
                lblFoto1.setText("");
                lblFoto1.setIcon(image);
                //funcionario.setFoto(image);
                
                //Verifica se a imagem foi adicionada ao label e passa a mostrar
                //o label de orientações para alterar a imagem.
                //Caso a imagem não tenha sido adicionada, ou tenha sido removida,
                //para de mostrar o label de orientações para alterar a imagem
            }
        }
    }
    
    /**
     * Popula as caixas de seleção (ComboBoxes) com a lista atualizada de plantas do estoque.
     * <p>
     * Este método é invocado durante a inicialização para garantir que o usuário possa 
     * trocar as plantas envolvidas no cruzamento por quaisquer outras sementes/plantas 
     * presentes na base de dados.
     * </p>
     */
    private void carregarPlantasDoBanco() {
        try {
            Controller.SementeController sementeController = new Controller.SementeController();
            java.util.List<model.Semente> sementes = sementeController.listarSementes();
            
            cmbPlanta1.removeAllItems();
            cmbPlanta2.removeAllItems();

            cmbPlanta1.addItem("Selecione uma planta...");
            cmbPlanta2.addItem("Selecione uma planta...");

            for (model.Semente s : sementes) {
                cmbPlanta1.addItem(s.getNome());
                cmbPlanta2.addItem(s.getNome());
            }
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
    
    /**
     * Identificador único do cruzamento que está sendo editado.
     */
    private Integer idEdicao;

    /**
     * Construtor principal da tela de edição.
     * <p>
     * Além de inicializar os componentes e fontes, este construtor recebe um objeto 
     * {@link model.Cruzamento}. Se o objeto não for nulo, o ID é armazenado para a 
     * atualização posterior e todos os campos da tela (comboboxes, textos e áreas 
     * de observação) são preenchidos com os dados atuais do registro.
     * </p>
     *
     * @param parent     O formulário pai (Frame) que invocou este diálogo.
     * @param modal      Define se a janela bloqueia o acesso à tela principal.
     * @param cruzamento O objeto contendo os dados atuais vindos do banco de dados.
     */
    public EditarCruzamento(java.awt.Frame parent, boolean modal, model.Cruzamento cruzamento) {
        super(parent, modal);
        initComponents();
        aplicarFonteCustomizada();
        carregarPlantasDoBanco(); // Carrega as opções primeiro

        if (cruzamento != null) {
            this.idEdicao = cruzamento.getId();

            // Seleciona a planta certa na ComboBox
            cmbPlanta1.setSelectedItem(cruzamento.getPlanta1Nome());
            cmbPlanta2.setSelectedItem(cruzamento.getPlanta2Nome());

            // Preenche o resto
            txtEspecie1.setText(cruzamento.getPlanta1Especie());
            txtViabilidade1.setText(cruzamento.getPlanta1Viabilidade());
            txtAreaObservacao1.setText(cruzamento.getPlanta1Observacao());

            txtEspecie2.setText(cruzamento.getPlanta2Especie());
            txtViabilidade2.setText(cruzamento.getPlanta2Viabilidade());
            txtAreaObservacao2.setText(cruzamento.getPlanta2Observacao());

            // Deixa tudo com a cor dourada
            java.awt.Color dourado = new java.awt.Color(212, 175, 55);
            txtEspecie1.setForeground(dourado); txtViabilidade1.setForeground(dourado);
            txtEspecie2.setForeground(dourado); txtViabilidade2.setForeground(dourado);
        }
    }
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(EditarCruzamento.class.getName());

    /**
     * Construtor secundário para inicialização sem dados prévios (uso interno do NetBeans).
     *
     * @param parent O formulário pai.
     * @param modal  Estado de modalidade.
     */
    public EditarCruzamento(java.awt.Frame parent, boolean modal) {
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
        lblNovoCruzamento = new javax.swing.JLabel();
        pnlLinhaDecorativa = new javax.swing.JPanel();
        pnlMain = new javax.swing.JPanel();
        lblNome1 = new javax.swing.JLabel();
        lblEspecie1 = new javax.swing.JLabel();
        txtEspecie1 = new javax.swing.JTextField();
        lblViabilidade1 = new javax.swing.JLabel();
        lblObservacao1 = new javax.swing.JLabel();
        sclObservacao1 = new javax.swing.JScrollPane();
        txtAreaObservacao1 = new javax.swing.JTextArea();
        pnlLinhaDivisora = new javax.swing.JPanel();
        lblNome2 = new javax.swing.JLabel();
        lblEspecie2 = new javax.swing.JLabel();
        txtEspecie2 = new javax.swing.JTextField();
        lblViabilidade2 = new javax.swing.JLabel();
        lblObservacao2 = new javax.swing.JLabel();
        sclObservacao2 = new javax.swing.JScrollPane();
        txtAreaObservacao2 = new javax.swing.JTextArea();
        cmbPlanta2 = new javax.swing.JComboBox<>();
        cmbPlanta1 = new javax.swing.JComboBox<>();
        txtViabilidade2 = new javax.swing.JTextField();
        txtViabilidade1 = new javax.swing.JTextField();
        lblFoto1 = new javax.swing.JLabel();
        lblFoto2 = new javax.swing.JLabel();
        btnSalvar = new javax.swing.JButton();
        btnCancelar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(898, 422));

        pnlBackground.setBackground(new java.awt.Color(10, 10, 10));
        pnlBackground.setForeground(new java.awt.Color(212, 175, 55));
        pnlBackground.setMinimumSize(new java.awt.Dimension(898, 422));

        lblNovoCruzamento.setBackground(new java.awt.Color(10, 10, 10));
        lblNovoCruzamento.setForeground(new java.awt.Color(212, 175, 55));
        lblNovoCruzamento.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblNovoCruzamento.setText("Editar Cruzamento");
        lblNovoCruzamento.setToolTipText("");
        lblNovoCruzamento.setHorizontalTextPosition(javax.swing.SwingConstants.LEFT);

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

        pnlMain.setBackground(new java.awt.Color(30, 30, 30));
        pnlMain.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        pnlMain.setMinimumSize(new java.awt.Dimension(880, 277));

        lblNome1.setBackground(new java.awt.Color(10, 10, 10));
        lblNome1.setForeground(new java.awt.Color(212, 175, 55));
        lblNome1.setText("Nome:");

        lblEspecie1.setBackground(new java.awt.Color(10, 10, 10));
        lblEspecie1.setForeground(new java.awt.Color(212, 175, 55));
        lblEspecie1.setText("Espécie:");

        txtEspecie1.setBackground(new java.awt.Color(10, 10, 10));
        txtEspecie1.setForeground(new java.awt.Color(106, 78, 28));
        txtEspecie1.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(212, 175, 55), 1, true));
        txtEspecie1.setMinimumSize(new java.awt.Dimension(64, 26));
        txtEspecie1.setPreferredSize(new java.awt.Dimension(70, 26));

        lblViabilidade1.setBackground(new java.awt.Color(10, 10, 10));
        lblViabilidade1.setForeground(new java.awt.Color(212, 175, 55));
        lblViabilidade1.setText("Viabilidade:");

        lblObservacao1.setBackground(new java.awt.Color(10, 10, 10));
        lblObservacao1.setForeground(new java.awt.Color(212, 175, 55));
        lblObservacao1.setText("Observação:");

        txtAreaObservacao1.setBackground(new java.awt.Color(10, 10, 10));
        txtAreaObservacao1.setColumns(20);
        txtAreaObservacao1.setForeground(new java.awt.Color(212, 175, 55));
        txtAreaObservacao1.setRows(5);
        sclObservacao1.setViewportView(txtAreaObservacao1);

        pnlLinhaDivisora.setBackground(new java.awt.Color(217, 175, 55));
        pnlLinhaDivisora.setMinimumSize(new java.awt.Dimension(1, 200));

        javax.swing.GroupLayout pnlLinhaDivisoraLayout = new javax.swing.GroupLayout(pnlLinhaDivisora);
        pnlLinhaDivisora.setLayout(pnlLinhaDivisoraLayout);
        pnlLinhaDivisoraLayout.setHorizontalGroup(
            pnlLinhaDivisoraLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1, Short.MAX_VALUE)
        );
        pnlLinhaDivisoraLayout.setVerticalGroup(
            pnlLinhaDivisoraLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 492, Short.MAX_VALUE)
        );

        lblNome2.setBackground(new java.awt.Color(10, 10, 10));
        lblNome2.setForeground(new java.awt.Color(212, 175, 55));
        lblNome2.setText("Nome:");

        lblEspecie2.setBackground(new java.awt.Color(10, 10, 10));
        lblEspecie2.setForeground(new java.awt.Color(212, 175, 55));
        lblEspecie2.setText("Espécie:");

        txtEspecie2.setEditable(false);
        txtEspecie2.setBackground(new java.awt.Color(10, 10, 10));
        txtEspecie2.setForeground(new java.awt.Color(106, 78, 28));
        txtEspecie2.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(212, 175, 55), 1, true));
        txtEspecie2.setMinimumSize(new java.awt.Dimension(64, 26));
        txtEspecie2.setPreferredSize(new java.awt.Dimension(70, 26));

        lblViabilidade2.setBackground(new java.awt.Color(10, 10, 10));
        lblViabilidade2.setForeground(new java.awt.Color(212, 175, 55));
        lblViabilidade2.setText("Viabilidade:");

        lblObservacao2.setBackground(new java.awt.Color(10, 10, 10));
        lblObservacao2.setForeground(new java.awt.Color(212, 175, 55));
        lblObservacao2.setText("Observação:");

        txtAreaObservacao2.setBackground(new java.awt.Color(10, 10, 10));
        txtAreaObservacao2.setColumns(20);
        txtAreaObservacao2.setForeground(new java.awt.Color(212, 175, 55));
        txtAreaObservacao2.setRows(5);
        sclObservacao2.setViewportView(txtAreaObservacao2);

        cmbPlanta2.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cmbPlanta2.addItemListener(this::cmbPlanta2ItemStateChanged);

        cmbPlanta1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cmbPlanta1.addItemListener(this::cmbPlanta1ItemStateChanged);
        cmbPlanta1.addActionListener(this::cmbPlanta1ActionPerformed);

        txtViabilidade2.setEditable(false);
        txtViabilidade2.setBackground(new java.awt.Color(10, 10, 10));
        txtViabilidade2.setForeground(new java.awt.Color(106, 78, 28));
        txtViabilidade2.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(212, 175, 55), 1, true));
        txtViabilidade2.setMinimumSize(new java.awt.Dimension(64, 26));
        txtViabilidade2.setPreferredSize(new java.awt.Dimension(70, 26));

        txtViabilidade1.setEditable(false);
        txtViabilidade1.setBackground(new java.awt.Color(10, 10, 10));
        txtViabilidade1.setForeground(new java.awt.Color(106, 78, 28));
        txtViabilidade1.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(212, 175, 55), 1, true));
        txtViabilidade1.setMinimumSize(new java.awt.Dimension(64, 26));
        txtViabilidade1.setPreferredSize(new java.awt.Dimension(70, 26));

        lblFoto1.setBackground(new java.awt.Color(10, 10, 10));
        lblFoto1.setForeground(new java.awt.Color(212, 175, 55));
        lblFoto1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblFoto1.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(212, 175, 55), 1, true));
        lblFoto1.setEnabled(false);
        lblFoto1.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        lblFoto1.setPreferredSize(new java.awt.Dimension(237, 2));
        lblFoto1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblFoto1MouseClicked(evt);
            }
        });

        lblFoto2.setBackground(new java.awt.Color(10, 10, 10));
        lblFoto2.setForeground(new java.awt.Color(212, 175, 55));
        lblFoto2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblFoto2.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(212, 175, 55), 1, true));
        lblFoto2.setEnabled(false);
        lblFoto2.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        lblFoto2.setPreferredSize(new java.awt.Dimension(237, 2));
        lblFoto2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblFoto2MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout pnlMainLayout = new javax.swing.GroupLayout(pnlMain);
        pnlMain.setLayout(pnlMainLayout);
        pnlMainLayout.setHorizontalGroup(
            pnlMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlMainLayout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addGroup(pnlMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(lblObservacao1)
                    .addComponent(lblNome1)
                    .addComponent(lblEspecie1)
                    .addComponent(lblViabilidade1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(cmbPlanta1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblFoto1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtEspecie1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtViabilidade1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(sclObservacao1, javax.swing.GroupLayout.PREFERRED_SIZE, 313, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(41, 41, 41)
                .addComponent(pnlLinhaDivisora, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 41, Short.MAX_VALUE)
                .addGroup(pnlMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(pnlMainLayout.createSequentialGroup()
                        .addGroup(pnlMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(lblEspecie2)
                            .addComponent(lblViabilidade2)
                            .addComponent(lblNome2))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(pnlMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(cmbPlanta2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblFoto2, javax.swing.GroupLayout.DEFAULT_SIZE, 313, Short.MAX_VALUE)
                            .addComponent(txtEspecie2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtViabilidade2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(pnlMainLayout.createSequentialGroup()
                        .addComponent(lblObservacao2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(sclObservacao2, javax.swing.GroupLayout.PREFERRED_SIZE, 313, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(35, 35, 35))
        );
        pnlMainLayout.setVerticalGroup(
            pnlMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlMainLayout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addGroup(pnlMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlMainLayout.createSequentialGroup()
                        .addComponent(lblFoto1, javax.swing.GroupLayout.PREFERRED_SIZE, 237, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(34, 34, 34)
                        .addGroup(pnlMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(cmbPlanta1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblNome1))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(pnlMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtEspecie1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblEspecie1))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(pnlMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtViabilidade1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblViabilidade1))
                        .addGroup(pnlMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(pnlMainLayout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(sclObservacao1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(pnlMainLayout.createSequentialGroup()
                                .addGap(14, 14, 14)
                                .addComponent(lblObservacao1))))
                    .addGroup(pnlMainLayout.createSequentialGroup()
                        .addComponent(lblFoto2, javax.swing.GroupLayout.PREFERRED_SIZE, 237, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(34, 34, 34)
                        .addGroup(pnlMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblNome2)
                            .addComponent(cmbPlanta2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(9, 9, 9)
                        .addGroup(pnlMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtEspecie2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblEspecie2))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(pnlMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblViabilidade2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtViabilidade2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(pnlMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(sclObservacao2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(pnlMainLayout.createSequentialGroup()
                                .addGap(10, 10, 10)
                                .addComponent(lblObservacao2)))))
                .addGap(22, 22, 22))
            .addGroup(pnlMainLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pnlLinhaDivisora, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        btnSalvar.setBackground(new java.awt.Color(212, 175, 55));
        btnSalvar.setForeground(new java.awt.Color(10, 10, 10));
        btnSalvar.setText("Salvar");
        btnSalvar.setMaximumSize(new java.awt.Dimension(100, 25));
        btnSalvar.setMinimumSize(new java.awt.Dimension(100, 25));
        btnSalvar.setPreferredSize(new java.awt.Dimension(100, 25));
        btnSalvar.addActionListener(this::btnSalvarActionPerformed);

        btnCancelar.setBackground(new java.awt.Color(10, 10, 10));
        btnCancelar.setForeground(new java.awt.Color(212, 22, 35));
        btnCancelar.setText("Cancelar");
        btnCancelar.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnCancelar.setMaximumSize(new java.awt.Dimension(100, 25));
        btnCancelar.setMinimumSize(new java.awt.Dimension(100, 25));
        btnCancelar.setPreferredSize(new java.awt.Dimension(100, 25));
        btnCancelar.addActionListener(this::btnCancelarActionPerformed);

        javax.swing.GroupLayout pnlBackgroundLayout = new javax.swing.GroupLayout(pnlBackground);
        pnlBackground.setLayout(pnlBackgroundLayout);
        pnlBackgroundLayout.setHorizontalGroup(
            pnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlBackgroundLayout.createSequentialGroup()
                .addGroup(pnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addGroup(pnlBackgroundLayout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnSalvar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnCancelar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(40, 40, 40))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, pnlBackgroundLayout.createSequentialGroup()
                        .addGap(19, 19, 19)
                        .addGroup(pnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(pnlMain, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(pnlLinhaDecorativa, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 76, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblNovoCruzamento, javax.swing.GroupLayout.Alignment.LEADING))))
                .addContainerGap(78, Short.MAX_VALUE))
        );
        pnlBackgroundLayout.setVerticalGroup(
            pnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlBackgroundLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblNovoCruzamento)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(pnlLinhaDecorativa, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(pnlMain, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnCancelar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSalvar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(40, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlBackground, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pnlBackground, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /**
     * Processa a gravação das alterações efetuadas no cruzamento.
     * <p>
     * Coleta as novas informações inseridas na tela, incluindo as plantas selecionadas 
     * nas comboboxes e as observações. Invoca o método {@code atualizarCruzamento} 
     * no Controller, passando o {@code idEdicao} para garantir que o registro correto 
     * seja modificado na base de dados.
     * </p>
     *
     * @param evt Evento de clique no botão "Salvar".
     */
    private void btnSalvarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSalvarActionPerformed
        try {
        // Pega os dados atuais da tela
        String n1 = cmbPlanta1.getSelectedItem().toString();
        String e1 = txtEspecie1.getText();
        String v1 = txtViabilidade1.getText();
        String o1 = txtAreaObservacao1.getText();

        String n2 = cmbPlanta2.getSelectedItem().toString();
        String e2 = txtEspecie2.getText();
        String v2 = txtViabilidade2.getText();
        String o2 = txtAreaObservacao2.getText();

        // Manda pro Controller (Note que NÃO TEM mais o Local aqui)
        Controller.CruzamentoController controller = new Controller.CruzamentoController();
        controller.atualizarCruzamento(idEdicao, n1, e1, v1, o1, n2, e2, v2, o2);

        JOptionPane.showMessageDialog(this, "Edição do cruzamento salva com sucesso!");
        this.dispose();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao atualizar: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnSalvarActionPerformed

    /**
     * Cancela a operação de edição após confirmação do usuário.
     * <p>
     * Exibe um alerta informando que as alterações não salvas serão perdidas. 
     * Caso confirmado, a janela é fechada e os recursos liberados.
     * </p>
     *
     * @param evt Evento de clique no botão "Cancelar".
     */
    private void btnCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelarActionPerformed
        int confirmacao = 0;
        confirmacao = JOptionPane.showConfirmDialog(rootPane, "Deseja realmente cancelar o cadastro?\nObs.: Os dados inseridos nesta tela serão perdidos!");
        if(confirmacao == JOptionPane.YES_OPTION){
            this.dispose();            
        }
    }//GEN-LAST:event_btnCancelarActionPerformed

    private void cmbPlanta2ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cmbPlanta2ItemStateChanged
        if (evt.getStateChange() == java.awt.event.ItemEvent.SELECTED) {
            if (cmbPlanta2.getSelectedItem() == null) return; // Segurança extra
            
            String selecionada = cmbPlanta2.getSelectedItem().toString();
            if (!selecionada.equals("Selecione uma planta...")) {
                try {
                    Controller.SementeController semController = new Controller.SementeController();
                    model.Semente s = semController.buscarPorNome(selecionada).get(0);

                    // PREENCHIMENTO AUTOMÁTICO (Textos)
                    txtEspecie2.setText(s.getEspecie());
                    txtViabilidade2.setText(s.getViabilidade());
                    txtEspecie2.setForeground(new java.awt.Color(212, 175, 55));
                    txtViabilidade2.setForeground(new java.awt.Color(212, 175, 55));

                    // --- CARREGAMENTO DA IMAGEM ---
                    if (s.getFoto() != null) {
                        javax.swing.ImageIcon image = new javax.swing.ImageIcon(s.getFoto());
                        
                        // Garante que o tamanho não seja 0 durante a inicialização da tela
                        int w = lblFoto2.getWidth() > 0 ? lblFoto2.getWidth() : 237;
                        int h = lblFoto2.getHeight() > 0 ? lblFoto2.getHeight() : 237;
                        
                        java.awt.Image nova = image.getImage().getScaledInstance(w, h, java.awt.Image.SCALE_SMOOTH);
                        
                        lblFoto2.setText(""); 
                        lblFoto2.setIcon(new javax.swing.ImageIcon(nova)); 
                    } else {
                        lblFoto2.setIcon(null);
                        lblFoto2.setText("Sem foto cadastrada");
                    }
                } catch (Exception e) {
                    System.err.println("Erro ao auto-preencher planta 2: " + e.getMessage());
                }
            } else {
                txtEspecie2.setText("");
                txtViabilidade2.setText("");
                lblFoto2.setIcon(null);
                lblFoto2.setText("");
            }
        }
    }//GEN-LAST:event_cmbPlanta2ItemStateChanged

    private void cmbPlanta1ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cmbPlanta1ItemStateChanged
        if (evt.getStateChange() == java.awt.event.ItemEvent.SELECTED) {
            if (cmbPlanta1.getSelectedItem() == null) return; // Segurança extra
            
            String selecionada = cmbPlanta1.getSelectedItem().toString();
            if (!selecionada.equals("Selecione uma planta...")) {
                try {
                    Controller.SementeController semController = new Controller.SementeController();
                    model.Semente s = semController.buscarPorNome(selecionada).get(0);

                    // PREENCHIMENTO AUTOMÁTICO (Textos)
                    txtEspecie1.setText(s.getEspecie());
                    txtViabilidade1.setText(s.getViabilidade());
                    txtEspecie1.setForeground(new java.awt.Color(212, 175, 55));
                    txtViabilidade1.setForeground(new java.awt.Color(212, 175, 55));

                    // --- CARREGAMENTO DA IMAGEM ---
                    if (s.getFoto() != null) {
                        javax.swing.ImageIcon image = new javax.swing.ImageIcon(s.getFoto());
                        
                        // Garante que o tamanho não seja 0 durante a inicialização da tela
                        int w = lblFoto1.getWidth() > 0 ? lblFoto1.getWidth() : 237;
                        int h = lblFoto1.getHeight() > 0 ? lblFoto1.getHeight() : 237;
                        
                        java.awt.Image nova = image.getImage().getScaledInstance(w, h, java.awt.Image.SCALE_SMOOTH);
                        
                        lblFoto1.setText(""); 
                        lblFoto1.setIcon(new javax.swing.ImageIcon(nova)); 
                    } else {
                        lblFoto1.setIcon(null);
                        lblFoto1.setText("Sem foto cadastrada");
                    }
                } catch (Exception e) {
                    System.err.println("Erro ao auto-preencher planta 1: " + e.getMessage());
                }
            } else {
                txtEspecie1.setText("");
                txtViabilidade1.setText("");
                lblFoto1.setIcon(null);
                lblFoto1.setText("");
            }
        }
    }//GEN-LAST:event_cmbPlanta1ItemStateChanged

    private void cmbPlanta1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbPlanta1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbPlanta1ActionPerformed

    private void lblFoto1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblFoto1MouseClicked
        getFoto();
    }//GEN-LAST:event_lblFoto1MouseClicked

    private void lblFoto2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblFoto2MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_lblFoto2MouseClicked

    /**
     * Ponto de entrada para execução independente da janela de edição.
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
                EditarCruzamento dialog = new EditarCruzamento(new javax.swing.JFrame(), true);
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
    private javax.swing.JButton btnSalvar;
    private javax.swing.JComboBox<String> cmbPlanta1;
    private javax.swing.JComboBox<String> cmbPlanta2;
    private javax.swing.JLabel lblEspecie1;
    private javax.swing.JLabel lblEspecie2;
    private javax.swing.JLabel lblFoto1;
    private javax.swing.JLabel lblFoto2;
    private javax.swing.JLabel lblNome1;
    private javax.swing.JLabel lblNome2;
    private javax.swing.JLabel lblNovoCruzamento;
    private javax.swing.JLabel lblObservacao1;
    private javax.swing.JLabel lblObservacao2;
    private javax.swing.JLabel lblViabilidade1;
    private javax.swing.JLabel lblViabilidade2;
    private javax.swing.JPanel pnlBackground;
    private javax.swing.JPanel pnlLinhaDecorativa;
    private javax.swing.JPanel pnlLinhaDivisora;
    private javax.swing.JPanel pnlMain;
    private javax.swing.JScrollPane sclObservacao1;
    private javax.swing.JScrollPane sclObservacao2;
    private javax.swing.JTextArea txtAreaObservacao1;
    private javax.swing.JTextArea txtAreaObservacao2;
    private javax.swing.JTextField txtEspecie1;
    private javax.swing.JTextField txtEspecie2;
    private javax.swing.JTextField txtViabilidade1;
    private javax.swing.JTextField txtViabilidade2;
    // End of variables declaration//GEN-END:variables
}
