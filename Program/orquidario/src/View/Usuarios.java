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
 * Interface gráfica principal para a gestão e administração de utilizadores do sistema.
 * <p>
 * Esta classe é responsável por fornecer as ferramentas de visualização, filtragem 
 * e operações CRUD (Criar, Ler, Atualizar e Eliminar) para o controlo de acesso ao 
 * Sistema de Gestão do Orquidário. Implementa uma interface baseada em {@code JFrame} 
 * com suporte a temas escuros e tipografia personalizada.
 * </p>
 * * @author bruno
 * @version 1.0
 */
public class Usuarios extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Usuarios.class.getName());

    /**
     * Configura e aplica fontes tipográficas externas aos componentes da interface.
     * <p>
     * Tenta carregar os ficheiros {@code .ttf} do diretório de recursos do projeto. 
     * Define estilos específicos para títulos de secção e botões de navegação, 
     * assegurando a consistência visual com a marca do Orquidário.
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
            Font fonteSubtitulo = fonteMSBase.deriveFont(Font.BOLD, 17.25f);
            
            // 4. Aplica aos seus JLabels (substitua pelos nomes reais das suas variáveis)
            lblTitulo.setFont(fonteTitulo);
            lblSubtitulo.setFont(fonteSubtitulo);
            btnSementes.setFont(fonteSubtitulo);
            btnPlantas.setFont(fonteSubtitulo);
            btnCruzamentos.setFont(fonteSubtitulo);
            btnClientes.setFont(fonteSubtitulo);
            btnRelatoritos.setFont(fonteSubtitulo);
            btnPaginaIncial.setFont(fonteSubtitulo);
            
            lblControleUsuarios.setFont(fonteTitulomain);
            
            btnNovo.setFont(fonteSubtitulo);
            btnEditar.setFont(fonteSubtitulo);
            btnExcluir.setFont(fonteSubtitulo);
        } catch (Exception e) {
            System.err.println("Erro ao carregar a fonte: " + e.getMessage());
            // Se der erro, o Java continuará usando a fonte padrão do sistema
        }
    }
    
    /**
     * Atualiza o conteúdo da tabela de utilizadores através de uma consulta ao Controller.
     * <p>
     * Este método limpa o modelo atual da tabela e preenche-o com os dados devolvidos 
     * pelo {@link Controller.UsuarioController}. Permite a filtragem dinâmica baseada 
     * no nome ou e-mail do utilizador.
     * </p>
     * * @param termoPesquisa Cadeia de caracteres para filtrar os resultados. 
     * Se estiver vazia, carrega todos os utilizadores.
     */
    public void carregarDados(String termoPesquisa) {
        
        DefaultTableModel modelo = (DefaultTableModel) tblUsuario.getModel();

        //limpa a tabela antes de carregar
        modelo.setRowCount(0);
        
        try {
            
            Controller.UsuarioController controller = new Controller.UsuarioController();
            List<model.Usuario> lista = controller.buscarUsuarios(termoPesquisa);
            
           
            for (model.Usuario u : lista) {
                modelo.addRow(new Object[]{
                    false,                  // Coluna 0: Checkbox
                    u.getNome(),            // Coluna 1: Nome
                    u.getLogin(),           // Coluna 2: Email/Login
                    u.getNivelAcesso(),     // Coluna 3: Nível (ADMINISTRADOR/OPERADOR)
                    u.getCpf()              // Coluna 4: CPF
                });
            }
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Erro ao carregar dados do banco: " + e.getMessage());
        }
    }
    
    /**
     * Construtor padrão da classe {@code Usuarios}.
     * <p>
     * Inicializa os componentes da interface, configura o dimensionamento da janela 
     * para ocupar o espaço útil do monitor (respeitando a barra de tarefas) e aplica 
     * a estilização visual ao cabeçalho da tabela de utilizadores. Inicia a vista 
     * carregando todos os registos presentes na base de dados.
     * </p>
     */
    public Usuarios() {
        Usuario usuarioLogado = SessaoUsuario.getInstancia().getUsuarioLogado();
        if(usuarioLogado.getNivelAcesso() == NivelAcesso.ADMINISTRADOR){
            initComponents();
            setLocationRelativeTo(null);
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
    
        javax.swing.table.JTableHeader header = tblUsuario.getTableHeader();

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
        
        javax.swing.table.TableColumnModel colunas = tblUsuario.getColumnModel();

        // Verifica se as colunas já foram criadas para evitar erros
        if (colunas.getColumnCount() > 0) {

            // Coluna 0: Checkbox (Trava exatamente em 40 pixels)
            colunas.getColumn(0).setMinWidth(80);
            colunas.getColumn(0).setMaxWidth(80);
            colunas.getColumn(0).setPreferredWidth(80);

            // Coluna 1: Nome (Deixa livre para esticar, mas define um tamanho inicial bom)
            colunas.getColumn(1).setMinWidth(670);
            colunas.getColumn(1).setMaxWidth(670);
            colunas.getColumn(1).setPreferredWidth(670);

            // Coluna 2: Login
            colunas.getColumn(2).setMinWidth(150);
            colunas.getColumn(2).setMaxWidth(150);
            colunas.getColumn(2).setPreferredWidth(150);

            // Coluna 3: Nível de Acesso (Trava em 120 pixels)
            colunas.getColumn(3).setMinWidth(150);
            colunas.getColumn(3).setMaxWidth(150);
            colunas.getColumn(3).setPreferredWidth(150);

            // Coluna 4: CPF (Trava em 120 pixels, ideal para o formato de CPF)
            colunas.getColumn(4).setMinWidth(150);
            colunas.getColumn(4).setMaxWidth(150);
            colunas.getColumn(4).setPreferredWidth(150);
        }

        //Impede que o usuário tente arrastar e redimensionar 
        tblUsuario.getTableHeader().setResizingAllowed(false);
        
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
        btnCruzamentos = new javax.swing.JButton();
        btnClientes = new javax.swing.JButton();
        btnRelatoritos = new javax.swing.JButton();
        btnPaginaIncial = new javax.swing.JButton();
        pnlMain = new javax.swing.JPanel();
        lblControleUsuarios = new javax.swing.JLabel();
        pnlLinhaDecorativa = new javax.swing.JPanel();
        txtBarraPesquisa = new javax.swing.JTextField();
        sclUuarios = new javax.swing.JScrollPane();
        tblUsuario = new javax.swing.JTable();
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
        setPreferredSize(new java.awt.Dimension(1920, 1080));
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

        btnCruzamentos.setBackground(new java.awt.Color(10, 10, 10));
        btnCruzamentos.setForeground(new java.awt.Color(212, 175, 55));
        btnCruzamentos.setText("Cruzamentos");
        btnCruzamentos.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnCruzamentos.setMaximumSize(new java.awt.Dimension(150, 40));
        btnCruzamentos.setMinimumSize(new java.awt.Dimension(150, 30));
        btnCruzamentos.setPreferredSize(new java.awt.Dimension(150, 40));
        btnCruzamentos.addActionListener(this::btnCruzamentosActionPerformed);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.insets = new java.awt.Insets(0, 10, 0, 10);
        pnlBotoes.add(btnCruzamentos, gridBagConstraints);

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

        lblControleUsuarios.setBackground(new java.awt.Color(10, 10, 10));
        lblControleUsuarios.setForeground(new java.awt.Color(212, 175, 55));
        lblControleUsuarios.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblControleUsuarios.setText("Controle de usuários");
        lblControleUsuarios.setToolTipText("");
        lblControleUsuarios.setHorizontalTextPosition(javax.swing.SwingConstants.LEFT);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.FIRST_LINE_START;
        gridBagConstraints.insets = new java.awt.Insets(0, 0, 10, 0);
        pnlMain.add(lblControleUsuarios, gridBagConstraints);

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
        txtBarraPesquisa.setText("Pesquise por nome ou e-mail");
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

        sclUuarios.setBackground(new java.awt.Color(30, 30, 30));
        sclUuarios.setForeground(new java.awt.Color(212, 175, 55));
        sclUuarios.setViewportBorder(new javax.swing.border.LineBorder(new java.awt.Color(212, 175, 55), 2, true));
        sclUuarios.setMinimumSize(new java.awt.Dimension(1200, 400));
        sclUuarios.setPreferredSize(new java.awt.Dimension(1200, 400));

        tblUsuario.setBackground(new java.awt.Color(30, 30, 30));
        tblUsuario.setForeground(new java.awt.Color(212, 175, 55));
        tblUsuario.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Selecionar", "Nome", "Email", "Nivel de Acesso", "CPF"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Boolean.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class
            };
            boolean[] canEdit = new boolean [] {
                true, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblUsuario.setGridColor(new java.awt.Color(212, 175, 55));
        tblUsuario.setMaximumSize(new java.awt.Dimension(2147483647, 400));
        tblUsuario.setMinimumSize(new java.awt.Dimension(1200, 400));
        tblUsuario.setPreferredSize(new java.awt.Dimension(1200, 400));
        sclUuarios.setViewportView(tblUsuario);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        pnlMain.add(sclUuarios, gridBagConstraints);

        pnlBotoesCRUD.setBackground(new java.awt.Color(10, 10, 10));
        pnlBotoesCRUD.setLayout(new java.awt.GridBagLayout());

        btnNovo.setBackground(new java.awt.Color(212, 175, 55));
        btnNovo.setForeground(new java.awt.Color(10, 10, 10));
        btnNovo.setText("Novo Usuário");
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
     * Fecha a janela atual de gestão de utilizadores e liberta os recursos associados.
     * * @param evt Evento de ação disparado pelo botão de regresso à Página Inicial.
     */
    private void btnPaginaIncialActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPaginaIncialActionPerformed
        this.dispose(); 
    }//GEN-LAST:event_btnPaginaIncialActionPerformed

    /**
     * Abre a interface de criação de novos utilizadores.
     * <p>
     * Instancia o diálogo {@link NovoUsuario} de forma modal. Após o fecho da 
     * janela de registo, invoca automaticamente a atualização da tabela de dados.
     * </p>
     * * @param evt Evento de ação do botão "Novo Usuário".
     */
    private void btnNovoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNovoActionPerformed
       
        NovoUsuario novoUsuario = new NovoUsuario(this, true);
        novoUsuario.setLocationRelativeTo(this);
        novoUsuario.setVisible(true); // O sistema pausa aqui e espera a janelinha fechar
        
        // ASSIM QUE A JANELINHA FECHAR, O CÓDIGO CONTINUA AQUI:
        carregarDados(""); // Manda a tabela ir no banco e puxar os dados atualizados!
    }//GEN-LAST:event_btnNovoActionPerformed

    /**
     * Executa a filtragem em tempo real enquanto o utilizador digita na barra de pesquisa.
     * * @param evt Evento de teclado (tecla libertada) no campo de texto de pesquisa.
     */
    private void txtBarraPesquisaKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtBarraPesquisaKeyReleased
    // Toda vez que o usuário soltar uma tecla, a tabela recarrega filtrada
        String pesquisa = txtBarraPesquisa.getText();
        
        // Ignora a mensagem padrão que você colocou na caixa
        if (pesquisa.equals("Pesquise por nome ou e-mail")) {
            carregarDados("");
        } else {
            carregarDados(pesquisa);
        }
    }//GEN-LAST:event_txtBarraPesquisaKeyReleased

    /**
     * Processa a remoção de utilizadores selecionados na tabela.
     * <p>
     * Percorre a lista de registos, identifica os itens marcados via checkbox e 
     * solicita a confirmação do utilizador antes de proceder à exclusão definitiva 
     * na base de dados através do Controller.
     * </p>
     * * @param evt Evento de ação do botão "Excluir".
     */
    private void btnExcluirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExcluirActionPerformed
        javax.swing.table.DefaultTableModel modelo = (javax.swing.table.DefaultTableModel) tblUsuario.getModel();
        Controller.UsuarioController controller = new Controller.UsuarioController();
        
        boolean apagouAlguem = false;
        boolean selecionouAlguem = false;

        try {
            // percorre todas as linhas da tabela (de baixo para cima para evitar erros ao remover linhas)
            for (int i = modelo.getRowCount() - 1; i >= 0; i--) {
                Boolean selecionado = (Boolean) modelo.getValueAt(i, 0);
                
                if(selecionado != null && selecionado){
                    selecionouAlguem = true; 
                    
                    int confirmacao = 0;
                    confirmacao = JOptionPane.showConfirmDialog(rootPane, "Deseja realmente excluir o cadastro com nome "+modelo.getValueAt(i,1)+"\ne-mail "+modelo.getValueAt(i,2)+"?\n");
                    if(confirmacao == JOptionPane.YES_OPTION){
                        
                        String emailUsuario = modelo.getValueAt(i, 2).toString();
                        controller.excluirPorEmail(emailUsuario);
                        apagouAlguem = true;
                    }
                }
            }
            if (apagouAlguem) {
                javax.swing.JOptionPane.showMessageDialog(this, "Usuário(s) excluído(s) com sucesso!");
                carregarDados(""); // aq atualiza a tabela para sumir com a linha
                
            } else if (!selecionouAlguem) { 
               
                javax.swing.JOptionPane.showMessageDialog(this, "Selecione pelo menos um usuário na caixa para excluir.", "Aviso", javax.swing.JOptionPane.WARNING_MESSAGE);
            }
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Erro ao excluir: " + e.getMessage(), "Erro", javax.swing.JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnExcluirActionPerformed

    /**
     * Inicia o processo de edição para o utilizador selecionado.
     * <p>
     * Localiza o registo marcado na tabela, recupera o objeto {@code Usuario} completo 
     * e abre o diálogo de edição {@link EditarUsuario}.
     * </p>
     * * @param evt Evento de ação do botão "Editar".
     */
    private void btnEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarActionPerformed
    javax.swing.table.DefaultTableModel modelo = (javax.swing.table.DefaultTableModel) tblUsuario.getModel();
        Controller.UsuarioController controller = new Controller.UsuarioController();
        String emailSelecionado = null;

        // Procura qual linha está com a Checkbox marcada
        for (int i = 0; i < modelo.getRowCount(); i++) {
            Boolean selecionado = (Boolean) modelo.getValueAt(i, 0);
            if (selecionado != null && selecionado) {
                emailSelecionado = modelo.getValueAt(i, 2).toString(); // A coluna 2 é onde fica o Login/Email
                break; // Achou um marcado, já pode parar o loop
            }
        }

        if (emailSelecionado != null) {
            try {
                // Busca o objeto completo no banco
                model.Usuario usuarioParaEditar = controller.buscarPorEmail(emailSelecionado);
                
                // Abre a tela de Edição passando o usuário
                EditarUsuario dialog = new EditarUsuario(this, true, usuarioParaEditar);
                dialog.setLocationRelativeTo(this); // Centraliza na tela
                dialog.setVisible(true); // O código pausa aqui até a tela de edição ser fechada
                
                // Assim que a tela de edição fechar, recarrega a tabela para mostrar os novos dados!
                carregarDados(""); 
                
            } catch (Exception e) {
                javax.swing.JOptionPane.showMessageDialog(this, "Erro ao abrir edição: " + e.getMessage());
            }
        } else {
             javax.swing.JOptionPane.showMessageDialog(this, "Selecione um usuário na caixa para editar.", "Aviso", javax.swing.JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_btnEditarActionPerformed

    /**
     * Realiza a transição de contexto para o módulo de Gestão de Sementes.
     * * @param evt Evento de ação do botão "Sementes".
     */
    private void btnSementesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSementesActionPerformed
        View.Sementes telaSementes = new View.Sementes();
        telaSementes.setLocationRelativeTo(null); // Centraliza na tela
        telaSementes.setVisible(true);
        
        this.dispose();
    }//GEN-LAST:event_btnSementesActionPerformed

    /**
     * Realiza a transição de contexto para o módulo de Cruzamentos.
     * * @param evt Evento de ação do botão "Cruzamentos".
     */
    private void btnCruzamentosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCruzamentosActionPerformed
        Cruzamentos cruzamentos = new Cruzamentos();
        cruzamentos.setLocationRelativeTo(null);
        cruzamentos.setVisible(true);
        
        this.dispose();
    }//GEN-LAST:event_btnCruzamentosActionPerformed

    /**
     * Gere o comportamento de "placeholder" quando o campo de pesquisa recebe foco.
     * Limpa o texto informativo padrão e ajusta a cor para o modo de edição.
     * * @param evt Evento de ganho de foco.
     */
    private void txtBarraPesquisaFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtBarraPesquisaFocusGained
        if (txtBarraPesquisa.getText().equals("Pesquise por nome ou e-mail")) {
            txtBarraPesquisa.setText("");
            txtBarraPesquisa.setForeground(new java.awt.Color(212, 175, 55));
        }
    }//GEN-LAST:event_txtBarraPesquisaFocusGained

    /**
     * Restaura o texto informativo de "placeholder" caso o campo de pesquisa 
     * seja abandonado sem conteúdo.
     * * @param evt Evento de perda de foco.
     */
    private void txtBarraPesquisaFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtBarraPesquisaFocusLost
        if (txtBarraPesquisa.getText().isEmpty()) {
            txtBarraPesquisa.setForeground(new java.awt.Color(106, 78, 28));
            txtBarraPesquisa.setText("Pesquise por nome ou e-mail");
        }
    }//GEN-LAST:event_txtBarraPesquisaFocusLost

    private void btnClientesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClientesActionPerformed
        View.Clientes telaClientes = new View.Clientes();
        telaClientes.setLocationRelativeTo(null); // Centraliza na tela
        telaClientes.setVisible(true);
        
        this.dispose();
    }//GEN-LAST:event_btnClientesActionPerformed

    private void btnPlantasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPlantasActionPerformed
        View.Plantas telaPlantas = new View.Plantas();
        telaPlantas.setLocationRelativeTo(null); // Centraliza na tela
        telaPlantas.setVisible(true);
        
        this.dispose();
    }//GEN-LAST:event_btnPlantasActionPerformed

    private void btnRelatoritosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRelatoritosActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnRelatoritosActionPerformed

    /**
     * Ponto de entrada da aplicação para o módulo de utilizadores.
     * <p>
     * Tenta configurar o Look and Feel "Nimbus" para garantir uma renderização 
     * moderna dos componentes Swing e inicia a Thread de interface gráfica.
     * </p>
     * * @param args Argumentos da linha de comando (não utilizados).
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
        
        /* Create and display the form if the loged user access level is ADMINISTRATOR*/
        java.awt.EventQueue.invokeLater(() -> new Usuarios().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnClientes;
    private javax.swing.JButton btnCruzamentos;
    private javax.swing.JButton btnEditar;
    private javax.swing.JButton btnExcluir;
    private javax.swing.JButton btnNovo;
    private javax.swing.JButton btnPaginaIncial;
    private javax.swing.JButton btnPlantas;
    private javax.swing.JButton btnRelatoritos;
    private javax.swing.JButton btnSementes;
    private javax.swing.JLabel lblControleUsuarios;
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
    private javax.swing.JScrollPane sclUuarios;
    private javax.swing.JTable tblUsuario;
    private javax.swing.JTextField txtBarraPesquisa;
    // End of variables declaration//GEN-END:variables
}
