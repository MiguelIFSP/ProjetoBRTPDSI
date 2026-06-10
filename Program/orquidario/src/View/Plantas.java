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
 * Interface gráfica para o gerenciamento (CRUD) de Sementes e Plantas.
 * <p>
 * Esta classe permite a visualização, pesquisa, adição, edição e exclusão de registros 
 * do inventário botânico do orquidário. Apresenta os dados em uma tabela customizada 
 * ({@code JTable}) para integrar com o tema escuro/dourado do sistema.
 * </p>
 *
 * @author bruno
 * @version 1.0
 */
public class Plantas extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Plantas.class.getName());

    /**
     * Configura a tipografia da tela importando e aplicando fontes customizadas aos componentes.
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
            Font fonteBotoesCRUD = fonteMSBase.deriveFont(Font.BOLD, 17.25f);
            
            // 4. Aplica aos seus JLabels (substitua pelos nomes reais das suas variáveis)
            lblTitulo.setFont(fonteTitulo);
            lblSubtitulo.setFont(fonteSubtitulo);
            btnUsuarios.setFont(fonteSubtitulo);
            btnSementes.setFont(fonteSubtitulo);
            btnCultivos.setFont(fonteSubtitulo);
            btnCruzamentos.setFont(fonteSubtitulo);
            btnClientes.setFont(fonteSubtitulo);
            btnRelatoritos.setFont(fonteSubtitulo);
            btnPaginaIncial.setFont(fonteSubtitulo);
            
            lblControlePlantas.setFont(fonteTitulomain);
            
            btnNovo.setFont(fonteSubtitulo);
            btnEditar.setFont(fonteSubtitulo);
            btnExcluir.setFont(fonteSubtitulo);
            
            Font fonteSubtituloBotoes = fonteMSBase.deriveFont(Font.BOLD, 10f);
            lblNome.setFont(fonteSubtitulo);
            lblLocalizacao.setFont(fonteSubtituloBotoes);
            
        } catch (Exception e) {
            System.err.println("Erro ao carregar a fonte: " + e.getMessage());
            // Se der erro, o Java continuará usando a fonte padrão do sistema
        }
    }
    
    /**
     * Consulta o banco de dados via {@link Controller.SementeController} e popula a tabela da interface.
     * <p>
     * Este método limpa o modelo atual da tabela e insere as linhas correspondentes aos 
     * registros encontrados. Pode ser usado para carregar todos os dados ou filtrar 
     * com base em um termo de pesquisa.
     * </p>
     *
     * @param termoPesquisa O nome ou espécie da semente a ser pesquisada. Passe uma string 
     * vazia ({@code ""}) para listar todos os registros.
     */
    public void carregarDados(String termoPesquisa) {
        // capturar o modelo da tabela
        DefaultTableModel modelo = (DefaultTableModel) tblSementes.getModel();

        // limpa a tabela antes de carregar
        modelo.setRowCount(0);
        
        try {
           
            Controller.SementeController controller = new Controller.SementeController();
            List<model.Semente> lista = controller.buscarPorNome(termoPesquisa);
            
            
            for (model.Semente s : lista) {
                modelo.addRow(new Object[]{
                    false,                  // Coluna 0: Selecionar (Checkbox)
                    s.getNome(),            // Coluna 1: Nome
                    s.getEspecie(),         // Coluna 2: Espécie
                    s.getOrigem(),          // Coluna 3: Origem
                    s.getViabilidade(),      // Coluna 4: Viabilidade
                    s.getQuantidade()       // Coluna 5: Quantidade
                });
            }
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Erro ao carregar sementes: " + e.getMessage());
        }
    }
    
    /**
     * Construtor padrão da tela de Gerenciamento de Sementes.
     * <p>
     * Configura a interface gráfica, maximiza a janela respeitando a barra de tarefas do 
     * sistema operacional e aplica renderizadores customizados ao cabeçalho da {@code JTable} 
     * para alinhá-la à identidade visual escura. Por fim, carrega a lista completa de sementes.
     * </p>
     */
    public Plantas() {
        initComponents();
        
        //Desabilitando visualização de compontentes não permitidos para Operador
        Usuario usuarioLogado = SessaoUsuario.getInstancia().getUsuarioLogado();
        if(usuarioLogado.getNivelAcesso() == NivelAcesso.OPERADOR){
            btnUsuarios.setEnabled(false);
            btnUsuarios.setVisible(false);
            
            btnExcluir.setEnabled(false);
            btnExcluir.setVisible(false);
        }
        
        //Desabilitando visualização de componentes ainda não implementados
        btnClientes.setVisible(false);
        btnCultivos.setVisible(false);
        btnRelatoritos.setVisible(false);
        
        //Maximiza a tela e bloqueia o redimensionamento
        // 1. Captura o ambiente gráfico atual e os limites máximos permitidos (isso respeita a barra de tarefas)
        java.awt.GraphicsEnvironment env = java.awt.GraphicsEnvironment.getLocalGraphicsEnvironment();
        java.awt.Rectangle limitesDaTela = env.getMaximumWindowBounds();

        // 2. Define a janela exatamente com o tamanho desse espaço útil
        this.setBounds(limitesDaTela);

        // 3. bloqueio de redimensionamento
        this.setResizable(true);
    
        javax.swing.table.JTableHeader header = tblSementes.getTableHeader();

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
        
        javax.swing.table.TableColumnModel colunas = tblSementes.getColumnModel();

        // Verifica se as colunas já foram criadas para evitar erros
        if (colunas.getColumnCount() > 0) {

            // Coluna 0: Checkbox (Trava exatamente em 40 pixels)
            colunas.getColumn(0).setMinWidth(80);
            colunas.getColumn(0).setMaxWidth(80);
            colunas.getColumn(0).setPreferredWidth(80);

            colunas.getColumn(1).setMinWidth(435);
            colunas.getColumn(1).setMaxWidth(435);
            colunas.getColumn(1).setPreferredWidth(435);

            colunas.getColumn(2).setMinWidth(385);
            colunas.getColumn(2).setMaxWidth(385);
            colunas.getColumn(2).setPreferredWidth(385);

            colunas.getColumn(3).setMinWidth(150);
            colunas.getColumn(3).setMaxWidth(150);
            colunas.getColumn(3).setPreferredWidth(150);

            colunas.getColumn(4).setMinWidth(150);
            colunas.getColumn(4).setMaxWidth(150);
            colunas.getColumn(4).setPreferredWidth(150);
        }

        //Impede que o usuário tente arrastar e redimensionar 
        tblSementes.getTableHeader().setResizingAllowed(false);
        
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
        btnUsuarios = new javax.swing.JButton();
        btnCultivos = new javax.swing.JButton();
        btnCruzamentos = new javax.swing.JButton();
        btnClientes = new javax.swing.JButton();
        btnRelatoritos = new javax.swing.JButton();
        btnPaginaIncial = new javax.swing.JButton();
        btnSementes = new javax.swing.JButton();
        pnlMain = new javax.swing.JPanel();
        lblControlePlantas = new javax.swing.JLabel();
        pnlLinhaDecorativa = new javax.swing.JPanel();
        txtBarraPesquisa = new javax.swing.JTextField();
        sclSementes = new javax.swing.JScrollPane();
        tblSementes = new javax.swing.JTable();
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

        btnUsuarios.setBackground(new java.awt.Color(10, 10, 10));
        btnUsuarios.setForeground(new java.awt.Color(212, 175, 55));
        btnUsuarios.setText("Usuarios");
        btnUsuarios.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnUsuarios.setMaximumSize(new java.awt.Dimension(150, 40));
        btnUsuarios.setMinimumSize(new java.awt.Dimension(150, 30));
        btnUsuarios.setPreferredSize(new java.awt.Dimension(150, 40));
        btnUsuarios.addActionListener(this::btnUsuariosActionPerformed);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.insets = new java.awt.Insets(0, 0, 0, 10);
        pnlBotoes.add(btnUsuarios, gridBagConstraints);

        btnCultivos.setBackground(new java.awt.Color(10, 10, 10));
        btnCultivos.setForeground(new java.awt.Color(212, 175, 55));
        btnCultivos.setText("Cultivos");
        btnCultivos.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnCultivos.setMaximumSize(new java.awt.Dimension(150, 40));
        btnCultivos.setMinimumSize(new java.awt.Dimension(150, 30));
        btnCultivos.setPreferredSize(new java.awt.Dimension(150, 40));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.insets = new java.awt.Insets(0, 10, 0, 10);
        pnlBotoes.add(btnCultivos, gridBagConstraints);

        btnCruzamentos.setBackground(new java.awt.Color(10, 10, 10));
        btnCruzamentos.setForeground(new java.awt.Color(212, 175, 55));
        btnCruzamentos.setText("Cruzamentos");
        btnCruzamentos.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnCruzamentos.setMaximumSize(new java.awt.Dimension(150, 40));
        btnCruzamentos.setMinimumSize(new java.awt.Dimension(150, 30));
        btnCruzamentos.setPreferredSize(new java.awt.Dimension(150, 40));
        btnCruzamentos.addActionListener(this::btnCruzamentosActionPerformed);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 3;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.insets = new java.awt.Insets(0, 10, 0, 10);
        pnlBotoes.add(btnCruzamentos, gridBagConstraints);

        btnClientes.setBackground(new java.awt.Color(10, 10, 10));
        btnClientes.setForeground(new java.awt.Color(212, 175, 55));
        btnClientes.setText("Clientes");
        btnClientes.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnClientes.setMaximumSize(new java.awt.Dimension(150, 40));
        btnClientes.setMinimumSize(new java.awt.Dimension(150, 30));
        btnClientes.setPreferredSize(new java.awt.Dimension(150, 40));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 4;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.insets = new java.awt.Insets(0, 10, 0, 10);
        pnlBotoes.add(btnClientes, gridBagConstraints);

        btnRelatoritos.setBackground(new java.awt.Color(10, 10, 10));
        btnRelatoritos.setForeground(new java.awt.Color(212, 175, 55));
        btnRelatoritos.setText("Relatórios");
        btnRelatoritos.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnRelatoritos.setMaximumSize(new java.awt.Dimension(150, 40));
        btnRelatoritos.setMinimumSize(new java.awt.Dimension(150, 30));
        btnRelatoritos.setPreferredSize(new java.awt.Dimension(150, 40));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 5;
        gridBagConstraints.gridy = 0;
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
        gridBagConstraints.gridx = 6;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.insets = new java.awt.Insets(0, 10, 0, 0);
        pnlBotoes.add(btnPaginaIncial, gridBagConstraints);

        btnSementes.setBackground(new java.awt.Color(10, 10, 10));
        btnSementes.setForeground(new java.awt.Color(212, 175, 55));
        btnSementes.setText("Sementes");
        btnSementes.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnSementes.setMaximumSize(new java.awt.Dimension(150, 40));
        btnSementes.setMinimumSize(new java.awt.Dimension(150, 30));
        btnSementes.setPreferredSize(new java.awt.Dimension(150, 40));
        btnSementes.addActionListener(this::btnSementesActionPerformed);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.insets = new java.awt.Insets(0, 10, 0, 10);
        pnlBotoes.add(btnSementes, gridBagConstraints);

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

        lblControlePlantas.setBackground(new java.awt.Color(10, 10, 10));
        lblControlePlantas.setForeground(new java.awt.Color(212, 175, 55));
        lblControlePlantas.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblControlePlantas.setText("Controle de Plantas");
        lblControlePlantas.setToolTipText("");
        lblControlePlantas.setHorizontalTextPosition(javax.swing.SwingConstants.LEFT);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.FIRST_LINE_START;
        gridBagConstraints.insets = new java.awt.Insets(0, 0, 10, 0);
        pnlMain.add(lblControlePlantas, gridBagConstraints);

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
        txtBarraPesquisa.setText("Pesquise por nome ou espécie");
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

        tblSementes.setBackground(new java.awt.Color(30, 30, 30));
        tblSementes.setForeground(new java.awt.Color(212, 175, 55));
        tblSementes.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "Selecionar", "Nome", "Espécie", "Origem", "Viabilidade", "Quantidade"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Boolean.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class
            };
            boolean[] canEdit = new boolean [] {
                true, false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblSementes.setGridColor(new java.awt.Color(212, 175, 55));
        tblSementes.setMaximumSize(new java.awt.Dimension(2147483647, 400));
        tblSementes.setMinimumSize(new java.awt.Dimension(1200, 400));
        tblSementes.setPreferredSize(new java.awt.Dimension(1200, 400));
        sclSementes.setViewportView(tblSementes);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        pnlMain.add(sclSementes, gridBagConstraints);

        pnlBotoesCRUD.setBackground(new java.awt.Color(10, 10, 10));
        pnlBotoesCRUD.setLayout(new java.awt.GridBagLayout());

        btnNovo.setBackground(new java.awt.Color(212, 175, 55));
        btnNovo.setForeground(new java.awt.Color(10, 10, 10));
        btnNovo.setText("Nova Planta");
        btnNovo.setMaximumSize(new java.awt.Dimension(200, 40));
        btnNovo.setMinimumSize(new java.awt.Dimension(150, 30));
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
     * Fecha a tela atual para deixar somente a tela da Pagina Inicial
     * @param evt Evento de ação disparado pelo botão Pagina Inicial.
     */
    private void btnPaginaIncialActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPaginaIncialActionPerformed
        this.dispose();
    }//GEN-LAST:event_btnPaginaIncialActionPerformed

    /**
     * Acionado ao soltar uma tecla dentro da barra de pesquisa.
     * <p>
     * Implementa o filtro em tempo real. A cada tecla digitada, o texto atual é capturado 
     * e passado para o método {@link #carregarDados(String)}, que atualiza a tabela 
     * automaticamente ignorando o texto de dica padrão.
     * </p>
     *
     * @param evt Evento de teclado contendo a tecla solta.
     */
    private void txtBarraPesquisaKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtBarraPesquisaKeyReleased
    String pesquisa = txtBarraPesquisa.getText();
        
        if (pesquisa.equals("Pesquise por nome ou espécie")) {
            carregarDados("");
        } else {
            carregarDados(pesquisa);
        }
    }//GEN-LAST:event_txtBarraPesquisaKeyReleased

    /**
     * Executa a rotina de exclusão das sementes selecionadas na tabela.
     * Verifica os itens marcados na checkbox e solicita a deleção ao Controller.
     *
     * @param evt Evento de ação disparado pelo botão Excluir.
     */
    private void btnExcluirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExcluirActionPerformed
        Usuario usuarioLogado = SessaoUsuario.getInstancia().getUsuarioLogado();
        if(usuarioLogado.getNivelAcesso() == NivelAcesso.ADMINISTRADOR){
            javax.swing.table.DefaultTableModel modelo = (javax.swing.table.DefaultTableModel) tblSementes.getModel();
            Controller.SementeController controller = new Controller.SementeController();
            boolean apagouAlguma = false;

            try {
                // Percorre a tabela de baixo para cima
                for (int i = modelo.getRowCount() - 1; i >= 0; i--) {
                    Boolean selecionado = (Boolean) modelo.getValueAt(i, 0); 

                    if (selecionado != null && selecionado) {
                        // Pega o Nome da Semente (Coluna 1)
                        String nomeSemente = modelo.getValueAt(i, 1).toString();

                        // Verifica e Exclui do banco
                        int confirmacao = 0;
                        confirmacao = JOptionPane.showConfirmDialog(rootPane, "Deseja realmente excluir o cadastro com nome "+modelo.getValueAt(i,1)+"?");
                        if(confirmacao == JOptionPane.YES_OPTION){
                            controller.excluirPorNome(nomeSemente);
                            apagouAlguma = true;
                        }
                    }
                }

                if (apagouAlguma) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Semente(s) excluída(s) com sucesso do estoque!");
                    carregarDados(""); // Atualiza a tabela
                } else {
                    javax.swing.JOptionPane.showMessageDialog(this, "Selecione pelo menos uma semente na caixa para excluir.", "Aviso", javax.swing.JOptionPane.WARNING_MESSAGE);
                }

            } catch (Exception e) {
                javax.swing.JOptionPane.showMessageDialog(this, "Erro ao excluir: " + e.getMessage(), "Erro", javax.swing.JOptionPane.ERROR_MESSAGE);
            }
        }
    }//GEN-LAST:event_btnExcluirActionPerformed

    /**
     * Navega para a tela de Controle de Usuários.
     * Descarta a janela atual e centraliza a nova interface na tela.
     *
     * @param evt Evento de ação disparado pelo botão.
     */
    private void btnUsuariosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUsuariosActionPerformed
        Usuario usuarioLogado = SessaoUsuario.getInstancia().getUsuarioLogado();
        if(usuarioLogado.getNivelAcesso() == NivelAcesso.ADMINISTRADOR){
            Usuarios usuarios = new Usuarios();
            usuarios.setLocationRelativeTo(null); 
            usuarios.setVisible(true);

            this.dispose();
        }
    }//GEN-LAST:event_btnUsuariosActionPerformed
    
    /**
     * Acionado ao clicar no botão "Nova Semente".
     * <p>
     * Instancia e exibe a janela modal de cadastro ({@link NovaSemente}). 
     * A execução desta tela principal fica pausada até que a janela de cadastro seja 
     * fechada. Após o fechamento, a tabela é recarregada para exibir o novo item inserido.
     * </p>
     *
     * @param evt Evento de ação disparado pelo botão.
     */
    private void btnNovoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNovoActionPerformed
        NovaSemente nova = new NovaSemente(this, true);
        nova.setLocationRelativeTo(this);
        nova.setVisible(true);
        carregarDados(""); // Recarrega a tabela quando fechar
    }//GEN-LAST:event_btnNovoActionPerformed

    /**
     * Acionado ao clicar no botão "Editar".
     * <p>
     * Verifica qual semente está com a checkbox marcada na tabela. Se houver uma seleção 
     * válida, busca os dados completos no banco e abre a tela modal {@link EditarSemente} 
     * passando o objeto selecionado. Caso contrário, exibe um aviso solicitando a seleção.
     * </p>
     *
     * @param evt Evento de ação disparado pelo botão.
     */
    private void btnEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarActionPerformed
    javax.swing.table.DefaultTableModel modelo = (javax.swing.table.DefaultTableModel) tblSementes.getModel();
        Controller.SementeController controller = new Controller.SementeController();
        String nomeSelecionado = null;

        for (int i = 0; i < modelo.getRowCount(); i++) {
            Boolean selecionado = (Boolean) modelo.getValueAt(i, 0);
            if (selecionado != null && selecionado) {
                nomeSelecionado = modelo.getValueAt(i, 1).toString(); // Pega o nome
                break;
            }
        }

        if (nomeSelecionado != null) {
            try {
                // Busca no banco e abre a tela
                model.Semente semente = controller.buscarPorNome(nomeSelecionado).get(0);
                EditarSemente editar = new EditarSemente(this, true, semente);
                editar.setLocationRelativeTo(this);
                editar.setVisible(true);
                
                carregarDados(""); // Recarrega a tabela quando fechar
            } catch (Exception e) {
                javax.swing.JOptionPane.showMessageDialog(this, "Erro ao abrir edição: " + e.getMessage());
            }
        } else {
             javax.swing.JOptionPane.showMessageDialog(this, "Selecione uma semente para editar.");
        }
    }//GEN-LAST:event_btnEditarActionPerformed

    /**
     * Navega para a tela de Gerenciamento de Cruzamentos.
     * Descarta a janela atual e centraliza a nova interface na tela.
     *
     * @param evt Evento de ação disparado pelo botão.
     */
    private void btnCruzamentosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCruzamentosActionPerformed
        Cruzamentos cruzamentos = new Cruzamentos();
        cruzamentos.setLocationRelativeTo(null); 
        cruzamentos.setVisible(true);
        
        
        this.dispose();
    }//GEN-LAST:event_btnCruzamentosActionPerformed

    /**
     * Manipula o evento de ganho de foco (Focus Gained) na barra de pesquisa.
     * Remove o texto de dica ("Pesquise por nome ou espécie") e altera a cor 
     * da fonte para o dourado principal quando o usuário clica no campo.
     *
     * @param evt Evento de foco disparado pelo campo de texto.
     */
    private void txtBarraPesquisaFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtBarraPesquisaFocusGained
        if (txtBarraPesquisa.getText().equals("Pesquise por nome ou espécie")) {
            txtBarraPesquisa.setText("");
            txtBarraPesquisa.setForeground(new java.awt.Color(212, 175, 55));
        }
    }//GEN-LAST:event_txtBarraPesquisaFocusGained

    /**
     * Manipula o evento de perda de foco (Focus Lost) na barra de pesquisa.
     * Se o campo for abandonado vazio, restaura o texto de dica com uma cor mais escura.
     *
     * @param evt Evento de foco disparado pelo campo de texto.
     */
    private void txtBarraPesquisaFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtBarraPesquisaFocusLost
        if (txtBarraPesquisa.getText().isEmpty()) {
            txtBarraPesquisa.setForeground(new java.awt.Color(106, 78, 28));
            txtBarraPesquisa.setText("Pesquise por nome ou espécie");
        }
    }//GEN-LAST:event_txtBarraPesquisaFocusLost

    private void btnSementesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSementesActionPerformed
        Plantas plantas = new Plantas();
        plantas.setLocationRelativeTo(null); 
        plantas.setVisible(true);
        
        this.dispose();
    }//GEN-LAST:event_btnSementesActionPerformed

    /**
     * @param args the command line arguments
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
        java.awt.EventQueue.invokeLater(() -> new Plantas().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnClientes;
    private javax.swing.JButton btnCruzamentos;
    private javax.swing.JButton btnCultivos;
    private javax.swing.JButton btnEditar;
    private javax.swing.JButton btnExcluir;
    private javax.swing.JButton btnNovo;
    private javax.swing.JButton btnPaginaIncial;
    private javax.swing.JButton btnRelatoritos;
    private javax.swing.JButton btnSementes;
    private javax.swing.JButton btnUsuarios;
    private javax.swing.JLabel lblControlePlantas;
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
    private javax.swing.JTable tblSementes;
    private javax.swing.JTextField txtBarraPesquisa;
    // End of variables declaration//GEN-END:variables
}
