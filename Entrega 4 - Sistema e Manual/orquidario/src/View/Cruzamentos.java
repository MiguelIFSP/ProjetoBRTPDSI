/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package View;

import java.awt.Font;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import model.NivelAcesso;
import model.SessaoUsuario;
import model.Usuario;

/**
 * Interface gráfica principal para a gestão de Cruzamentos do orquidário.
 * <p>
 * A classe {@code Cruzamentos} compõe o módulo botânico do sistema, permitindo a 
 * visualização, pesquisa, edição e exclusão de registos de hibridação (cruzamentos 
 * entre plantas matrizes e doadoras). A interface utiliza uma tabela customizada e 
 * segue rigorosamente a identidade visual escura e dourada da aplicação.
 * </p>
 *
 * @author ALUNO
 * @version 1.0
 */
public class Cruzamentos extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Cruzamentos.class.getName());

    /**
     * Carrega e aplica as fontes tipográficas customizadas (PlayFair Display e Montserrat) 
     * aos componentes visuais da tela de cruzamentos.
     * <p>
     * Garante a consistência do design, aplicando derivações de tamanho e estilo apropriados 
     * para títulos, subtítulos e botões de navegação lateral.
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
            Font fonteSubtitulo = fonteMSBase.deriveFont(Font.BOLD, 17.25f);
            
            // 4. Aplica aos seus JLabels (substitua pelos nomes reais das suas variáveis)
            lblTitulo.setFont(fonteTitulo);
            lblSubtitulo.setFont(fonteSubtitulo);
            btnSementes.setFont(fonteSubtitulo);
            btnPlantas.setFont(fonteSubtitulo);
            btnUsuarios.setFont(fonteSubtitulo);
            btnClientes.setFont(fonteSubtitulo);
            btnRelatoritos.setFont(fonteSubtitulo);
            btnPaginaIncial.setFont(fonteSubtitulo);
            
            lblControleCruzamentos.setFont(fonteTitulomain);
            
            btnNovo.setFont(fonteSubtitulo);
            btnEditar.setFont(fonteSubtitulo);
            btnExcluir.setFont(fonteSubtitulo);
        } catch (Exception e) {
            System.err.println("Erro ao carregar a fonte: " + e.getMessage());
            // Se der erro, o Java continuará usando a fonte padrão do sistema
        }
    }
    
    /**
     * Popula a tabela de cruzamentos ({@code tblCruzamentos}) buscando os dados no banco.
     * <p>
     * Utiliza o {@link Controller.CruzamentoController} para recuperar uma lista de objetos 
     * {@code Cruzamento}. Aplica uma formatação amigável para as datas (Padrão DD/MM/AAAA) 
     * e lida graciosamente com registos antigos que não possuam data de cadastro inserindo um traço ("-").
     * </p>
     *
     * @param termoPesquisa O ID numérico ou nome da planta para filtrar os resultados. 
     * Passe {@code ""} para carregar a lista completa.
     */
    public void carregarDados(String termoPesquisa) {
        javax.swing.table.DefaultTableModel modelo = (javax.swing.table.DefaultTableModel) tblCruzamentos.getModel();
        modelo.setRowCount(0); // Limpa a tabela para não duplicar quando atualizar
        
        try {
            Controller.CruzamentoController controller = new Controller.CruzamentoController();
            java.util.List<model.Cruzamento> lista = controller.buscarCruzamentos(termoPesquisa);
            
            // Formatador para a Data ficar no padrão brasileiro (DD/MM/AAAA)
            java.time.format.DateTimeFormatter formatador = java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy");

            for (model.Cruzamento c : lista) {
                // Se a data de cadastro existir, formata. Se for antiga (antes da gente criar isso), fica com um traço "-"
                String dataFormatada = (c.getDataCadastro() != null) ? c.getDataCadastro().format(formatador) : "-";

                modelo.addRow(new Object[]{
                    false,                  // Coluna 0: Checkbox
                    c.getId(),              // Coluna 1: Código (ID)
                    c.getPlanta1Nome(),     // Coluna 2: Matriz
                    c.getPlanta2Nome(),     // Coluna 3: Doadora
                    c.getPlanta1Observacao(), // Coluna 4: Obs Matriz
                    c.getPlanta2Observacao(), // Coluna 5: Obs Doadora
                    dataFormatada           // Coluna 6: Data de Cadastro
                });
            }
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Erro ao carregar cruzamentos: " + e.getMessage());
        }
    }
    
    /**
     * Construtor padrão da tela de Controle de Cruzamentos.
     * <p>
     * Inicializa os componentes do formulário, oculta temporariamente módulos ainda não 
     * implementados (Clientes, Cultivos, Relatórios), maximiza a janela respeitando a 
     * área útil da tela e aplica a renderização customizada ao cabeçalho da tabela.
     * </p>
     */
    public Cruzamentos() {
        initComponents();
        setLocationRelativeTo(null);
        
        //Desabilitando botões não permitidos para nível de acesso operador
        Usuario usuarioLogado = SessaoUsuario.getInstancia().getUsuarioLogado();
        if(usuarioLogado.getNivelAcesso() == NivelAcesso.OPERADOR){
            btnUsuarios.setEnabled(false);
            btnUsuarios.setVisible(false);
            
            btnExcluir.setEnabled(false);
            btnExcluir.setVisible(false);
        }
        
        //Desabilitando visualização de componentes ainda não implementados
        btnRelatoritos.setVisible(false);
        
        //Maximiza a tela e bloqueia o redimensionamento
        // 1. Captura o ambiente gráfico atual e os limites máximos permitidos (isso respeita a barra de tarefas)
        java.awt.GraphicsEnvironment env = java.awt.GraphicsEnvironment.getLocalGraphicsEnvironment();
        java.awt.Rectangle limitesDaTela = env.getMaximumWindowBounds();

        // 2. Define a janela exatamente com o tamanho desse espaço útil
        this.setBounds(limitesDaTela);

        // 3. bloqueio de redimensionamento
        this.setResizable(true);
    
        javax.swing.table.JTableHeader header = tblCruzamentos.getTableHeader();

        // Aplica um renderizador customizado para sobrescrever o visual padrão cinza
        header.setDefaultRenderer(new javax.swing.table.DefaultTableCellRenderer() {
            @Override
            public java.awt.Component getTableCellRendererComponent(javax.swing.JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                javax.swing.JLabel label = (javax.swing.JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

                // 1. Cor de fundo do cabeçalho (Ajuste os valores RGB para o exato tom de fundo da sua tela)
                label.setBackground(new java.awt.Color(30, 30, 30)); 

                // 2. Cor do texto (Ajuste para o tom de dourado/amarelo do seu protótipo)
                label.setForeground(new java.awt.Color(212, 175, 55)); 

                // 3. Fonte do cabeçalho (Deixando em negrito e um pouco maior)
                label.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 14));

                // 4. Alinhamento do texto
                label.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);

                // 5. Borda: Remove a borda 3D padrão e coloca uma linha fina embaixo para separar dos dados
                label.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(80, 80, 80)));

                return label;
            }
        });

        // Impede que o usuário arraste as colunas trocando a ordem (opcional, mas recomendado para telas de gestão)
        header.setReorderingAllowed(false);
        
        javax.swing.table.TableColumnModel colunas = tblCruzamentos.getColumnModel();

        // Verifica se as colunas já foram criadas para evitar erros
        if (colunas.getColumnCount() > 0) {
            colunas.getColumn(0).setMinWidth(80);
            colunas.getColumn(0).setMaxWidth(80);
            colunas.getColumn(0).setPreferredWidth(80);

            colunas.getColumn(1).setMinWidth(215);
            colunas.getColumn(1).setMaxWidth(215);
            colunas.getColumn(1).setPreferredWidth(215);

            colunas.getColumn(2).setMinWidth(150);
            colunas.getColumn(2).setMaxWidth(150);
            colunas.getColumn(2).setPreferredWidth(150);

            colunas.getColumn(3).setMinWidth(150);
            colunas.getColumn(3).setMaxWidth(150);
            colunas.getColumn(3).setPreferredWidth(150);

            colunas.getColumn(4).setMinWidth(150);
            colunas.getColumn(4).setMaxWidth(150);
            colunas.getColumn(4).setPreferredWidth(150);
            
            colunas.getColumn(5).setMinWidth(240);
            colunas.getColumn(5).setMaxWidth(240);
            colunas.getColumn(5).setPreferredWidth(240);
            
            colunas.getColumn(6).setMinWidth(215);
            colunas.getColumn(6).setMaxWidth(215);
            colunas.getColumn(6).setPreferredWidth(215);
            
        }

        //Impede que o usuário tente arrastar e redimensionar 
        tblCruzamentos.getTableHeader().setResizingAllowed(false);
        
        aplicarFonteCustomizada();
        carregarDados("");
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        pnlHeader = new javax.swing.JPanel();
        pnlLogoENome = new javax.swing.JPanel();
        lblLogo = new javax.swing.JLabel();
        lblTitulo = new javax.swing.JLabel();
        lblSubtitulo = new javax.swing.JLabel();
        pnlBotoes = new javax.swing.JPanel();
        btnSementes = new javax.swing.JButton();
        btnPlantas = new javax.swing.JButton();
        btnUsuarios = new javax.swing.JButton();
        btnClientes = new javax.swing.JButton();
        btnRelatoritos = new javax.swing.JButton();
        btnPaginaIncial = new javax.swing.JButton();
        pnlMain = new javax.swing.JPanel();
        lblControleCruzamentos = new javax.swing.JLabel();
        pnlLinhaDecorativa = new javax.swing.JPanel();
        txtBarraPesquisa = new javax.swing.JTextField();
        sclSementes = new javax.swing.JScrollPane();
        tblCruzamentos = new javax.swing.JTable();
        pnlBotoesCRUD = new javax.swing.JPanel();
        btnNovo = new javax.swing.JButton();
        btnEditar = new javax.swing.JButton();
        btnExcluir = new javax.swing.JButton();
        pnlFooter = new javax.swing.JPanel();
        lblNome = new javax.swing.JLabel();
        lblLocalizacao = new javax.swing.JLabel();
        pnlSeparadorBottom = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setBackground(new java.awt.Color(10, 10, 10));
        setResizable(false);

        pnlHeader.setBackground(new java.awt.Color(30, 30, 30));
        pnlHeader.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(212, 175, 55)));
        pnlHeader.setMaximumSize(new java.awt.Dimension(2147483647, 180));
        pnlHeader.setMinimumSize(new java.awt.Dimension(1280, 180));
        pnlHeader.setPreferredSize(new java.awt.Dimension(1280, 180));
        pnlHeader.setRequestFocusEnabled(false);

        pnlLogoENome.setBackground(new java.awt.Color(10, 10, 10));
        pnlLogoENome.setLayout(new java.awt.GridBagLayout());

        lblLogo.setBackground(new java.awt.Color(10, 10, 10));
        lblLogo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/logo128.jpg"))); // NOI18N
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridheight = 2;
        pnlLogoENome.add(lblLogo, gridBagConstraints);

        lblTitulo.setBackground(new java.awt.Color(10, 10, 10));
        lblTitulo.setForeground(new java.awt.Color(217, 175, 55));
        lblTitulo.setText("Sistema de Gestão");
        pnlLogoENome.add(lblTitulo, new java.awt.GridBagConstraints());

        lblSubtitulo.setForeground(new java.awt.Color(217, 175, 55));
        lblSubtitulo.setText("Orquidario");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        pnlLogoENome.add(lblSubtitulo, gridBagConstraints);

        pnlBotoes.setBackground(new java.awt.Color(30, 30, 30));
        pnlBotoes.setMinimumSize(new java.awt.Dimension(350, 100));
        pnlBotoes.setLayout(new java.awt.GridBagLayout());

        btnSementes.setBackground(new java.awt.Color(10, 10, 10));
        btnSementes.setForeground(new java.awt.Color(212, 175, 55));
        btnSementes.setText("Sementes");
        btnSementes.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnSementes.setMaximumSize(new java.awt.Dimension(150, 40));
        btnSementes.setMinimumSize(new java.awt.Dimension(150, 30));
        btnSementes.setPreferredSize(new java.awt.Dimension(150, 40));
        btnSementes.addActionListener(this::btnSementesActionPerformed);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.insets = new java.awt.Insets(0, 0, 0, 10);
        pnlBotoes.add(btnSementes, gridBagConstraints);

        btnPlantas.setBackground(new java.awt.Color(10, 10, 10));
        btnPlantas.setForeground(new java.awt.Color(212, 175, 55));
        btnPlantas.setText("Plantas");
        btnPlantas.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnPlantas.setMaximumSize(new java.awt.Dimension(150, 40));
        btnPlantas.setMinimumSize(new java.awt.Dimension(150, 30));
        btnPlantas.setPreferredSize(new java.awt.Dimension(150, 40));
        btnPlantas.addActionListener(this::btnPlantasActionPerformed);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.insets = new java.awt.Insets(0, 10, 0, 10);
        pnlBotoes.add(btnPlantas, gridBagConstraints);

        btnUsuarios.setBackground(new java.awt.Color(10, 10, 10));
        btnUsuarios.setForeground(new java.awt.Color(212, 175, 55));
        btnUsuarios.setText("Usuarios");
        btnUsuarios.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnUsuarios.setMaximumSize(new java.awt.Dimension(150, 40));
        btnUsuarios.setMinimumSize(new java.awt.Dimension(150, 30));
        btnUsuarios.setPreferredSize(new java.awt.Dimension(150, 40));
        btnUsuarios.addActionListener(this::btnUsuariosActionPerformed);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.insets = new java.awt.Insets(0, 10, 0, 10);
        pnlBotoes.add(btnUsuarios, gridBagConstraints);

        btnClientes.setBackground(new java.awt.Color(10, 10, 10));
        btnClientes.setForeground(new java.awt.Color(212, 175, 55));
        btnClientes.setText("Clientes");
        btnClientes.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnClientes.setMaximumSize(new java.awt.Dimension(150, 40));
        btnClientes.setMinimumSize(new java.awt.Dimension(150, 30));
        btnClientes.setPreferredSize(new java.awt.Dimension(150, 40));
        btnClientes.addActionListener(this::btnClientesActionPerformed);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.insets = new java.awt.Insets(0, 10, 0, 10);
        pnlBotoes.add(btnClientes, gridBagConstraints);

        btnRelatoritos.setBackground(new java.awt.Color(10, 10, 10));
        btnRelatoritos.setForeground(new java.awt.Color(212, 175, 55));
        btnRelatoritos.setText("Relatórios");
        btnRelatoritos.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnRelatoritos.setMaximumSize(new java.awt.Dimension(150, 40));
        btnRelatoritos.setMinimumSize(new java.awt.Dimension(150, 30));
        btnRelatoritos.setPreferredSize(new java.awt.Dimension(150, 40));
        btnRelatoritos.addActionListener(this::btnRelatoritosActionPerformed);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.insets = new java.awt.Insets(0, 10, 0, 10);
        pnlBotoes.add(btnRelatoritos, gridBagConstraints);

        btnPaginaIncial.setBackground(new java.awt.Color(10, 10, 10));
        btnPaginaIncial.setForeground(new java.awt.Color(212, 175, 55));
        btnPaginaIncial.setText("Pagina Inícial");
        btnPaginaIncial.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnPaginaIncial.setMaximumSize(new java.awt.Dimension(150, 40));
        btnPaginaIncial.setMinimumSize(new java.awt.Dimension(150, 30));
        btnPaginaIncial.setPreferredSize(new java.awt.Dimension(150, 40));
        btnPaginaIncial.addActionListener(this::btnPaginaIncialActionPerformed);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.insets = new java.awt.Insets(0, 10, 0, 0);
        pnlBotoes.add(btnPaginaIncial, gridBagConstraints);

        javax.swing.GroupLayout pnlHeaderLayout = new javax.swing.GroupLayout(pnlHeader);
        pnlHeader.setLayout(pnlHeaderLayout);
        pnlHeaderLayout.setHorizontalGroup(
            pnlHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlHeaderLayout.createSequentialGroup()
                .addGap(113, 113, 113)
                .addComponent(pnlLogoENome, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(pnlBotoes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(113, 113, 113))
        );
        pnlHeaderLayout.setVerticalGroup(
            pnlHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlHeaderLayout.createSequentialGroup()
                .addGroup(pnlHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlHeaderLayout.createSequentialGroup()
                        .addGap(34, 34, 34)
                        .addComponent(pnlLogoENome, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnlHeaderLayout.createSequentialGroup()
                        .addGap(54, 54, 54)
                        .addComponent(pnlBotoes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(63, Short.MAX_VALUE))
        );

        getContentPane().add(pnlHeader, java.awt.BorderLayout.PAGE_START);

        pnlMain.setBackground(new java.awt.Color(10, 10, 10));
        pnlMain.setForeground(new java.awt.Color(212, 175, 55));
        pnlMain.setPreferredSize(new java.awt.Dimension(1300, 310));
        pnlMain.setLayout(new java.awt.GridBagLayout());

        lblControleCruzamentos.setBackground(new java.awt.Color(10, 10, 10));
        lblControleCruzamentos.setForeground(new java.awt.Color(212, 175, 55));
        lblControleCruzamentos.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblControleCruzamentos.setText("Controle de Cruzamentos");
        lblControleCruzamentos.setToolTipText("");
        lblControleCruzamentos.setHorizontalTextPosition(javax.swing.SwingConstants.LEFT);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.FIRST_LINE_START;
        gridBagConstraints.insets = new java.awt.Insets(0, 0, 10, 0);
        pnlMain.add(lblControleCruzamentos, gridBagConstraints);

        pnlLinhaDecorativa.setBackground(new java.awt.Color(217, 175, 55));
        pnlLinhaDecorativa.setMinimumSize(new java.awt.Dimension(80, 10));

        javax.swing.GroupLayout pnlLinhaDecorativaLayout = new javax.swing.GroupLayout(pnlLinhaDecorativa);
        pnlLinhaDecorativa.setLayout(pnlLinhaDecorativaLayout);
        pnlLinhaDecorativaLayout.setHorizontalGroup(
            pnlLinhaDecorativaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 80, Short.MAX_VALUE)
        );
        pnlLinhaDecorativaLayout.setVerticalGroup(
            pnlLinhaDecorativaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 10, Short.MAX_VALUE)
        );

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.FIRST_LINE_START;
        gridBagConstraints.insets = new java.awt.Insets(0, 0, 30, 0);
        pnlMain.add(pnlLinhaDecorativa, gridBagConstraints);

        txtBarraPesquisa.setBackground(new java.awt.Color(10, 10, 10));
        txtBarraPesquisa.setForeground(new java.awt.Color(106, 78, 28));
        txtBarraPesquisa.setText("Pesquise por código ou nome");
        txtBarraPesquisa.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(212, 175, 55), 1, true));
        txtBarraPesquisa.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txtBarraPesquisaFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                txtBarraPesquisaFocusLost(evt);
            }
        });
        txtBarraPesquisa.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtBarraPesquisaKeyReleased(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(0, 0, 20, 0);
        pnlMain.add(txtBarraPesquisa, gridBagConstraints);

        sclSementes.setBackground(new java.awt.Color(30, 30, 30));
        sclSementes.setForeground(new java.awt.Color(212, 175, 55));
        sclSementes.setViewportBorder(new javax.swing.border.LineBorder(new java.awt.Color(212, 175, 55), 2, true));
        sclSementes.setMinimumSize(new java.awt.Dimension(1200, 400));
        sclSementes.setPreferredSize(new java.awt.Dimension(1200, 400));

        tblCruzamentos.setBackground(new java.awt.Color(30, 30, 30));
        tblCruzamentos.setForeground(new java.awt.Color(212, 175, 55));
        tblCruzamentos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "Selecionar", "Código", "Matriz", "Doadora", "Obs. Matriz", "Obs. Doadora", "Data de Cadastro"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Boolean.class, java.lang.Integer.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                true, false, false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblCruzamentos.setGridColor(new java.awt.Color(212, 175, 55));
        tblCruzamentos.setMaximumSize(new java.awt.Dimension(2147483647, 400));
        tblCruzamentos.setMinimumSize(new java.awt.Dimension(1200, 400));
        tblCruzamentos.setPreferredSize(new java.awt.Dimension(1200, 400));
        sclSementes.setViewportView(tblCruzamentos);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        pnlMain.add(sclSementes, gridBagConstraints);

        pnlBotoesCRUD.setBackground(new java.awt.Color(10, 10, 10));
        pnlBotoesCRUD.setLayout(new java.awt.GridBagLayout());

        btnNovo.setBackground(new java.awt.Color(212, 175, 55));
        btnNovo.setForeground(new java.awt.Color(10, 10, 10));
        btnNovo.setText("Novo Cruzamento");
        btnNovo.setMaximumSize(new java.awt.Dimension(200, 40));
        btnNovo.setMinimumSize(new java.awt.Dimension(200, 30));
        btnNovo.setPreferredSize(new java.awt.Dimension(200, 40));
        btnNovo.addActionListener(this::btnNovoActionPerformed);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.EAST;
        gridBagConstraints.insets = new java.awt.Insets(20, 0, 0, 10);
        pnlBotoesCRUD.add(btnNovo, gridBagConstraints);

        btnEditar.setBackground(new java.awt.Color(10, 10, 10));
        btnEditar.setForeground(new java.awt.Color(212, 175, 55));
        btnEditar.setText("Editar");
        btnEditar.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnEditar.setMaximumSize(new java.awt.Dimension(150, 40));
        btnEditar.setMinimumSize(new java.awt.Dimension(150, 30));
        btnEditar.setPreferredSize(new java.awt.Dimension(150, 40));
        btnEditar.addActionListener(this::btnEditarActionPerformed);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.EAST;
        gridBagConstraints.insets = new java.awt.Insets(20, 10, 0, 10);
        pnlBotoesCRUD.add(btnEditar, gridBagConstraints);

        btnExcluir.setBackground(new java.awt.Color(10, 10, 10));
        btnExcluir.setForeground(new java.awt.Color(212, 22, 35));
        btnExcluir.setText("Excluir");
        btnExcluir.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnExcluir.setMaximumSize(new java.awt.Dimension(150, 40));
        btnExcluir.setMinimumSize(new java.awt.Dimension(150, 30));
        btnExcluir.setPreferredSize(new java.awt.Dimension(150, 40));
        btnExcluir.addActionListener(this::btnExcluirActionPerformed);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.EAST;
        gridBagConstraints.insets = new java.awt.Insets(20, 10, 0, 0);
        pnlBotoesCRUD.add(btnExcluir, gridBagConstraints);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.EAST;
        pnlMain.add(pnlBotoesCRUD, gridBagConstraints);

        getContentPane().add(pnlMain, java.awt.BorderLayout.CENTER);

        pnlFooter.setBackground(new java.awt.Color(10, 10, 10));
        pnlFooter.setLayout(new java.awt.GridBagLayout());

        lblNome.setBackground(new java.awt.Color(10, 10, 10));
        lblNome.setForeground(new java.awt.Color(212, 175, 55));
        lblNome.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblNome.setText("Ricardo Vilches Aprile - Orquidario");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.insets = new java.awt.Insets(6, 6, 6, 6);
        pnlFooter.add(lblNome, gridBagConstraints);

        lblLocalizacao.setBackground(new java.awt.Color(10, 10, 10));
        lblLocalizacao.setForeground(new java.awt.Color(212, 175, 55));
        lblLocalizacao.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblLocalizacao.setText("São José do Rio Preto - SP");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.insets = new java.awt.Insets(6, 6, 6, 6);
        pnlFooter.add(lblLocalizacao, gridBagConstraints);

        pnlSeparadorBottom.setBackground(new java.awt.Color(217, 175, 55));
        pnlSeparadorBottom.setMinimumSize(new java.awt.Dimension(980, 2));
        pnlSeparadorBottom.setPreferredSize(new java.awt.Dimension(1080, 2));

        javax.swing.GroupLayout pnlSeparadorBottomLayout = new javax.swing.GroupLayout(pnlSeparadorBottom);
        pnlSeparadorBottom.setLayout(pnlSeparadorBottomLayout);
        pnlSeparadorBottomLayout.setHorizontalGroup(
            pnlSeparadorBottomLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1080, Short.MAX_VALUE)
        );
        pnlSeparadorBottomLayout.setVerticalGroup(
            pnlSeparadorBottomLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 2, Short.MAX_VALUE)
        );

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        pnlFooter.add(pnlSeparadorBottom, gridBagConstraints);

        getContentPane().add(pnlFooter, java.awt.BorderLayout.PAGE_END);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /**
     * Fecha a interface atual e retorna à tela anterior ou inicial do sistema.
     * @param evt Evento de clique do botão "Página Inicial".
     */
    private void btnPaginaIncialActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPaginaIncialActionPerformed
        this.dispose();     
    }//GEN-LAST:event_btnPaginaIncialActionPerformed

    /**
     * Acionado ao clicar no botão "Novo Cruzamento".
     * <p>
     * Abre a janela modal {@link NovoCruzamento} para o registo de uma nova hibridação. 
     * A execução desta classe fica suspensa até o fechamento do modal, momento em que 
     * a tabela é automaticamente recarregada com os dados atualizados.
     * </p>
     *
     * @param evt Evento de ação disparado pelo botão.
     */
    private void btnNovoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNovoActionPerformed
       
       NovoCruzamento novoCruzamento = new NovoCruzamento(this, true); 
        novoCruzamento.setLocationRelativeTo(this);
        novoCruzamento.setVisible(true); 
        
        // Esta linha só vai ser executada quando a telinha de NovoCruzamento fizer o this.dispose()
        carregarDados("");
    }//GEN-LAST:event_btnNovoActionPerformed

    /**
     * Realiza a pesquisa de cruzamentos em tempo real.
     * A cada tecla solta no campo de busca, o conteúdo é enviado ao método 
     * {@link #carregarDados(String)} para filtragem imediata na tabela.
     *
     * @param evt Evento de teclado contendo a tecla manipulada.
     */
    private void txtBarraPesquisaKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtBarraPesquisaKeyReleased
        String pesquisa = txtBarraPesquisa.getText();
        
        if (pesquisa.equals("Pesquise por código ou nome")) {
            carregarDados("");
        } else {
            carregarDados(pesquisa);
        }
    }//GEN-LAST:event_txtBarraPesquisaKeyReleased

    /**
     * Processa a remoção de registos de cruzamento selecionados na tabela.
     * <p>
     * Percorre o modelo da tabela de forma decrescente verificando a coluna de checkboxes. 
     * Para cada item selecionado, solicita confirmação e, se aprovado, invoca o Controller 
     * para deleção física no banco de dados com base no ID do cruzamento.
     * </p>
     *
     * @param evt Evento de ação disparado pelo botão "Excluir".
     */
    private void btnExcluirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExcluirActionPerformed
        Usuario usuarioLogado = SessaoUsuario.getInstancia().getUsuarioLogado();
        if(usuarioLogado.getNivelAcesso() == NivelAcesso.ADMINISTRADOR){
            javax.swing.table.DefaultTableModel modelo = (javax.swing.table.DefaultTableModel) tblCruzamentos.getModel();
            Controller.CruzamentoController controller = new Controller.CruzamentoController();
            
            boolean apagouAlgum = false;
            boolean selecionouAlgum = false; 

            try {
                for (int i = modelo.getRowCount() - 1; i >= 0; i--) {
                    Boolean selecionado = (Boolean) modelo.getValueAt(i, 0); 

                    if(selecionado != null && selecionado){
                        selecionouAlgum = true; 
                        
                        int confirmacao = JOptionPane.showConfirmDialog(rootPane, "Deseja realmente cancelar e excluir este cruzamento?");
                        if(confirmacao == JOptionPane.YES_OPTION){

                            Integer idCruzamento = (Integer) modelo.getValueAt(i, 1);
                            // Chama o método para deletar no banco passando o ID
                            controller.excluirPorId(idCruzamento); 
                            apagouAlgum = true;
                        }
                    }
                }
                
                if (apagouAlgum) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Cruzamento(s) excluído(s) com sucesso!");
                    carregarDados(""); 
                } else if (!selecionouAlgum) { 
                    
                    javax.swing.JOptionPane.showMessageDialog(this, "Selecione pelo menos um cruzamento na caixa para excluir.", "Aviso", javax.swing.JOptionPane.WARNING_MESSAGE);
                }

            } catch (Exception e) {
                javax.swing.JOptionPane.showMessageDialog(this, "Erro ao excluir: " + e.getMessage(), "Erro", javax.swing.JOptionPane.ERROR_MESSAGE);
            }
        }
    }//GEN-LAST:event_btnExcluirActionPerformed

    /**
     * Prepara a interface para a alteração de um cruzamento existente.
     * <p>
     * Identifica a linha selecionada via checkbox, recupera o ID correspondente e busca 
     * os dados completos no banco de dados. Em seguida, instancia e exibe a janela 
     * modal {@link EditarCruzamento} injetando o objeto encontrado.
     * </p>
     *
     * @param evt Evento de clique do botão "Editar".
     */
    private void btnEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarActionPerformed
    javax.swing.table.DefaultTableModel modelo = (javax.swing.table.DefaultTableModel) tblCruzamentos.getModel();
        Controller.CruzamentoController controller = new Controller.CruzamentoController();
        
        Integer idSelecionado = null;

       
        for (int i = 0; i < modelo.getRowCount(); i++) {
            Boolean selecionado = (Boolean) modelo.getValueAt(i, 0);
            if (selecionado != null && selecionado) {
                
                idSelecionado = (Integer) modelo.getValueAt(i, 1); 
                break;
            }
        }

        
        if (idSelecionado != null) {
            try {
                
                model.Cruzamento cruzamentoParaEditar = controller.buscarPorId(idSelecionado);
                
               
                EditarCruzamento dialog = new EditarCruzamento(this, true, cruzamentoParaEditar);
                dialog.setLocationRelativeTo(this); // Centraliza na tela
                dialog.setVisible(true); 
                
               
                carregarDados(""); 
                
            } catch (Exception e) {
                javax.swing.JOptionPane.showMessageDialog(this, "Erro ao abrir edição: " + e.getMessage(), "Erro", javax.swing.JOptionPane.ERROR_MESSAGE);
            }
        } else {
             
             javax.swing.JOptionPane.showMessageDialog(this, "Selecione um cruzamento na caixa para editar.", "Aviso", javax.swing.JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_btnEditarActionPerformed

    /**
     * Navega para o módulo de Gestão de Sementes.
     * Descarta a janela atual de cruzamentos e exibe a nova interface centralizada.
     *
     * @param evt Evento de clique do botão "Sementes".
     */
    private void btnSementesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSementesActionPerformed
        View.Sementes telaSementes = new View.Sementes();
        telaSementes.setLocationRelativeTo(null); // Centraliza na tela
        telaSementes.setVisible(true);
        
        this.dispose();
    }//GEN-LAST:event_btnSementesActionPerformed

    /**
     * Manipula o evento de ganho de foco do campo de pesquisa.
     * Remove o texto instrutivo ("Pesquise por código ou nome") e aplica a cor dourada para edição.
     *
     * @param evt Evento de ganho de foco.
     */
    private void txtBarraPesquisaFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtBarraPesquisaFocusGained
        if (txtBarraPesquisa.getText().equals("Pesquise por código ou nome")) {
            txtBarraPesquisa.setText("");
            txtBarraPesquisa.setForeground(new java.awt.Color(212, 175, 55));
        }
    }//GEN-LAST:event_txtBarraPesquisaFocusGained

    /**
     * Manipula o evento de perda de foco do campo de pesquisa.
     * Restaura o texto instrutivo caso o utilizador abandone o campo vazio.
     *
     * @param evt Evento de perda de foco.
     */
    private void txtBarraPesquisaFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtBarraPesquisaFocusLost
        if (txtBarraPesquisa.getText().isEmpty()) {
            txtBarraPesquisa.setForeground(new java.awt.Color(106, 78, 28));
            txtBarraPesquisa.setText("Pesquise por código ou nome");
        }
    }//GEN-LAST:event_txtBarraPesquisaFocusLost

    /**
     * Navega para o módulo de Controle de Usuários.
     * @param evt Evento de clique do botão "Usuarios".
     */
    private void btnUsuariosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUsuariosActionPerformed
        Usuario usuarioLogado = SessaoUsuario.getInstancia().getUsuarioLogado();
        if(usuarioLogado.getNivelAcesso() == NivelAcesso.ADMINISTRADOR){
            Usuarios usuarios = new Usuarios();
            usuarios.setLocationRelativeTo(null); // Centraliza na tela
            usuarios.setVisible(true);

            this.dispose();
        }
    }//GEN-LAST:event_btnUsuariosActionPerformed

    private void btnPlantasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPlantasActionPerformed
        View.Plantas plantas = new View.Plantas();
        plantas.setLocationRelativeTo(null); 
        plantas.setVisible(true);

        this.dispose();
    }//GEN-LAST:event_btnPlantasActionPerformed

    private void btnClientesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClientesActionPerformed
        Clientes clientes = new Clientes();
        clientes.setLocationRelativeTo(null); // Centraliza na tela
        clientes.setVisible(true);

        this.dispose();
    }//GEN-LAST:event_btnClientesActionPerformed

    private void btnRelatoritosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRelatoritosActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnRelatoritosActionPerformed

    /**
     * Método principal responsável por arrancar a tela de Cruzamentos de forma isolada.
     * Aplica o visual "Nimbus" padrão da arquitetura Java Swing.
     *
     * @param args Argumentos de inicialização (ignorados).
     */
    public void main(String args[]) {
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
        
        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new Cruzamentos().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnClientes;
    private javax.swing.JButton btnEditar;
    private javax.swing.JButton btnExcluir;
    private javax.swing.JButton btnNovo;
    private javax.swing.JButton btnPaginaIncial;
    private javax.swing.JButton btnPlantas;
    private javax.swing.JButton btnRelatoritos;
    private javax.swing.JButton btnSementes;
    private javax.swing.JButton btnUsuarios;
    private javax.swing.JLabel lblControleCruzamentos;
    private javax.swing.JLabel lblLocalizacao;
    private javax.swing.JLabel lblLogo;
    private javax.swing.JLabel lblNome;
    private javax.swing.JLabel lblSubtitulo;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JPanel pnlBotoes;
    private javax.swing.JPanel pnlBotoesCRUD;
    private javax.swing.JPanel pnlFooter;
    private javax.swing.JPanel pnlHeader;
    private javax.swing.JPanel pnlLinhaDecorativa;
    private javax.swing.JPanel pnlLogoENome;
    private javax.swing.JPanel pnlMain;
    private javax.swing.JPanel pnlSeparadorBottom;
    private javax.swing.JScrollPane sclSementes;
    private javax.swing.JTable tblCruzamentos;
    private javax.swing.JTextField txtBarraPesquisa;
    // End of variables declaration//GEN-END:variables
}
