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
import model.Cliente;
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
public class Clientes extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Clientes.class.getName());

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
            btnUsuarios.setFont(fonteSubtitulo);
            btnRelatoritos.setFont(fonteSubtitulo);
            btnPaginaIncial.setFont(fonteSubtitulo);
            
            lblControleClientes.setFont(fonteTitulomain);
            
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
        
        DefaultTableModel modelo = (DefaultTableModel) tblClientes.getModel();

        //limpa a tabela antes de carregar
        modelo.setRowCount(0);
        
        try {
            
            Controller.ClienteController controller = new Controller.ClienteController();
            List<model.Cliente> lista = controller.buscarClientes(termoPesquisa);
            
           
            for (model.Cliente u : lista) {
                modelo.addRow(new Object[]{
                    false,                  // Coluna 0: Checkbox
                    u.getNome(),            // Coluna 1: Nome
                    u.getEmail(),           // Coluna 2: Email/Login
                    u.getCpf(),             // Coluna 4: CPF
                    u.getEndereco()         // Coluna 5: Endereço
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
    public Clientes() {
        initComponents();
        setLocationRelativeTo(null);
        
        //Desaabilitando botões por nível de acesso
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
    
        javax.swing.table.JTableHeader header = tblClientes.getTableHeader();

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
        
        javax.swing.table.TableColumnModel colunas = tblClientes.getColumnModel();

        // Verifica se as colunas já foram criadas para evitar erros
       if (colunas.getColumnCount() > 0) {

            // Coluna 0: Checkbox (Trava exatamente em 80 pixels)
            colunas.getColumn(0).setMinWidth(80);
            colunas.getColumn(0).setMaxWidth(80);
            colunas.getColumn(0).setPreferredWidth(80);

            // Coluna 1: Nome (Deixa livre para esticar, mas define um tamanho inicial bom)
            colunas.getColumn(1).setMinWidth(670);
            colunas.getColumn(1).setMaxWidth(670);
            colunas.getColumn(1).setPreferredWidth (670);

            // Coluna 2: Email
            colunas.getColumn(2).setMinWidth(150);
            colunas.getColumn(2).setMaxWidth(150);
            colunas.getColumn(2).setPreferredWidth(150);

            // Coluna 3: CPF (Trava em 150 pixels, ideal para o formato de CPF)
            colunas.getColumn(3).setMinWidth(150);
            colunas.getColumn(3).setMaxWidth(150);
            colunas.getColumn(3).setPreferredWidth(150);
        }

        //Impede que o usuário tente arrastar e redimensionar 
        tblClientes.getTableHeader().setResizingAllowed(false);
        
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
        btnUsuarios = new javax.swing.JButton();
        btnRelatoritos = new javax.swing.JButton();
        btnPaginaIncial = new javax.swing.JButton();
        btnUsuario = new javax.swing.JPanel();
        lblControleClientes = new javax.swing.JLabel();
        pnlLinhaDecorativa = new javax.swing.JPanel();
        txtBarraPesquisa = new javax.swing.JTextField();
        sclClientes = new javax.swing.JScrollPane();
        tblClientes = new javax.swing.JTable();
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

        btnUsuario.setBackground(new java.awt.Color(10, 10, 10));
        btnUsuario.setForeground(new java.awt.Color(212, 175, 55));
        btnUsuario.setPreferredSize(new java.awt.Dimension(1300, 310));
        btnUsuario.setLayout(new java.awt.GridBagLayout());

        lblControleClientes.setBackground(new java.awt.Color(10, 10, 10));
        lblControleClientes.setForeground(new java.awt.Color(212, 175, 55));
        lblControleClientes.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblControleClientes.setText("Controle de clientes");
        lblControleClientes.setToolTipText("");
        lblControleClientes.setHorizontalTextPosition(javax.swing.SwingConstants.LEFT);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.FIRST_LINE_START;
        gridBagConstraints.insets = new java.awt.Insets(0, 0, 10, 0);
        btnUsuario.add(lblControleClientes, gridBagConstraints);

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
        btnUsuario.add(pnlLinhaDecorativa, gridBagConstraints);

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
        btnUsuario.add(txtBarraPesquisa, gridBagConstraints);

        sclClientes.setBackground(new java.awt.Color(30, 30, 30));
        sclClientes.setForeground(new java.awt.Color(212, 175, 55));
        sclClientes.setViewportBorder(new javax.swing.border.LineBorder(new java.awt.Color(212, 175, 55), 2, true));
        sclClientes.setMinimumSize(new java.awt.Dimension(1200, 400));
        sclClientes.setPreferredSize(new java.awt.Dimension(1200, 400));

        tblClientes.setBackground(new java.awt.Color(30, 30, 30));
        tblClientes.setForeground(new java.awt.Color(212, 175, 55));
        tblClientes.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Selecionar", "Nome", "Email", "CPF", "Endereço"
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
        tblClientes.setGridColor(new java.awt.Color(212, 175, 55));
        tblClientes.setMaximumSize(new java.awt.Dimension(2147483647, 400));
        tblClientes.setMinimumSize(new java.awt.Dimension(1200, 400));
        tblClientes.setPreferredSize(new java.awt.Dimension(1200, 400));
        sclClientes.setViewportView(tblClientes);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        btnUsuario.add(sclClientes, gridBagConstraints);

        pnlBotoesCRUD.setBackground(new java.awt.Color(10, 10, 10));
        pnlBotoesCRUD.setLayout(new java.awt.GridBagLayout());

        btnNovo.setBackground(new java.awt.Color(212, 175, 55));
        btnNovo.setForeground(new java.awt.Color(10, 10, 10));
        btnNovo.setText("Novo Cliente");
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
        btnUsuario.add(pnlBotoesCRUD, gridBagConstraints);

        getContentPane().add(btnUsuario, java.awt.BorderLayout.CENTER);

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
       // Instancia a tela modal de Novo Cliente
        NovoCliente novoCliente = new NovoCliente(this, true);
        novoCliente.setLocationRelativeTo(this); // Centraliza na tela
        novoCliente.setVisible(true); // O sistema pausa aqui e espera a janelinha fechar
        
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
        Usuario usuarioLogado = SessaoUsuario.getInstancia().getUsuarioLogado();
        
        if(usuarioLogado.getNivelAcesso() == NivelAcesso.ADMINISTRADOR){
            
            javax.swing.table.DefaultTableModel modelo = (javax.swing.table.DefaultTableModel) tblClientes.getModel();
            Controller.ClienteController controller = new Controller.ClienteController();
            
            boolean apagouAlguem = false;
            boolean selecionouAlguem = false;

            try {
                // Percorre todas as linhas da tabela (de baixo para cima para evitar erros ao remover linhas visuais)
                for (int i = modelo.getRowCount() - 1; i >= 0; i--) {
                    Boolean selecionado = (Boolean) modelo.getValueAt(i, 0); 

                    if(selecionado != null && selecionado){
                        selecionouAlguem = true; // 
                        
                        String nomeCliente = modelo.getValueAt(i, 1).toString();
                        String cpfCliente = modelo.getValueAt(i, 3).toString(); 
                        
                        int confirmacao = JOptionPane.showConfirmDialog(rootPane, 
                            "Deseja realmente excluir o cliente " + nomeCliente + "\nCPF: " + cpfCliente + "?\n",
                            "Confirmação de Exclusão", JOptionPane.YES_NO_OPTION);
                            
                        if(confirmacao == JOptionPane.YES_OPTION){
                            // Busca o cliente pelo CPF para pegar o ID e deletar
                            List<model.Cliente> busca = controller.buscarClientes(cpfCliente);
                            if (!busca.isEmpty()) {
                                controller.excluirCliente(busca.get(0).getId());
                                apagouAlguem = true;
                            }
                        }
                    }
                }
                
                if (apagouAlguem) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Cliente(s) excluído(s) com sucesso!");
                    carregarDados(""); // Atualiza a tabela para sumir com as linhas excluídas
                    
                } else if (!selecionouAlguem && modelo.getRowCount() > 0) {
                    
                    javax.swing.JOptionPane.showMessageDialog(this, "Selecione pelo menos um cliente na caixa para excluir.", "Aviso", javax.swing.JOptionPane.WARNING_MESSAGE);
                }
                
            } catch (Exception e) {
                javax.swing.JOptionPane.showMessageDialog(this, "Erro ao excluir: " + e.getMessage(), "Erro", javax.swing.JOptionPane.ERROR_MESSAGE);
            }
            
        } else {
             // Caso o botão não tenha sido escondido a tempo e o operador clique
             javax.swing.JOptionPane.showMessageDialog(this, "Acesso negado: Apenas Administradores podem excluir clientes.", "Permissão Negada", javax.swing.JOptionPane.ERROR_MESSAGE);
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
        javax.swing.table.DefaultTableModel modelo = (javax.swing.table.DefaultTableModel) tblClientes.getModel();
        Controller.ClienteController controller = new Controller.ClienteController();
        String cpfSelecionado = null;

        // Procura qual linha está com a Checkbox marcada
        for (int i = 0; i < modelo.getRowCount(); i++) {
            Boolean selecionado = (Boolean) modelo.getValueAt(i, 0);
            if (selecionado != null && selecionado) {
                cpfSelecionado = modelo.getValueAt(i, 3).toString(); // A coluna 3 é o CPF
                break; // Achou um marcado, já pode parar o loop
            }
        }

        if (cpfSelecionado != null) {
            try {
                // Busca o cliente completo no banco utilizando o filtro por CPF
                List<model.Cliente> busca = controller.buscarClientes(cpfSelecionado);
                
                if (!busca.isEmpty()) {
                    model.Cliente clienteParaEditar = busca.get(0);
                    
                    // Abre a tela de Edição passando o cliente
                    EditarClientes dialog = new EditarClientes(this, true, clienteParaEditar);
                    dialog.setLocationRelativeTo(this); // Centraliza na tela
                    dialog.setVisible(true); // O código pausa aqui até a tela de edição ser fechada
                    
                    // Assim que a tela de edição fechar, recarrega a tabela para mostrar os novos dados!
                    carregarDados(""); 
                }
            } catch (Exception e) {
                javax.swing.JOptionPane.showMessageDialog(this, "Erro ao abrir edição: " + e.getMessage());
            }
        } else {
             javax.swing.JOptionPane.showMessageDialog(this, "Selecione um cliente na caixa para editar.", "Aviso", javax.swing.JOptionPane.WARNING_MESSAGE);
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

    private void btnUsuariosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUsuariosActionPerformed
        Usuario usuarioLogado = SessaoUsuario.getInstancia().getUsuarioLogado();
        if(usuarioLogado.getNivelAcesso() == NivelAcesso.ADMINISTRADOR){
            View.Usuarios telaUsuarios = new View.Usuarios();
            telaUsuarios.setLocationRelativeTo(null); // Centraliza na tela
            telaUsuarios.setVisible(true);

            this.dispose();
        }
    }//GEN-LAST:event_btnUsuariosActionPerformed

    private void btnPlantasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPlantasActionPerformed
        Plantas plantas = new Plantas();
        plantas.setLocationRelativeTo(null); // Centraliza na tela
        plantas.setVisible(true);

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
        
        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new Clientes().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCruzamentos;
    private javax.swing.JButton btnEditar;
    private javax.swing.JButton btnExcluir;
    private javax.swing.JButton btnNovo;
    private javax.swing.JButton btnPaginaIncial;
    private javax.swing.JButton btnPlantas;
    private javax.swing.JButton btnRelatoritos;
    private javax.swing.JButton btnSementes;
    private javax.swing.JPanel btnUsuario;
    private javax.swing.JButton btnUsuarios;
    private javax.swing.JLabel lblControleClientes;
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
    private javax.swing.JPanel pnlSeparadorBottom;
    private javax.swing.JScrollPane sclClientes;
    private javax.swing.JTable tblClientes;
    private javax.swing.JTextField txtBarraPesquisa;
    // End of variables declaration//GEN-END:variables
}
