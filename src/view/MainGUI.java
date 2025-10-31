package view;

import org.jfree.chart.ChartPanel;  // Para o gráfico
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * View: Janela GUI moderna e simples. Tema Nimbus para visual flat/moderno.
 */
public class MainGUI extends JFrame {
    private JTextField txtSequencia;
    private JTextField txtFrames;
    private JTextArea txtResultado;
    private JButton btnSimular;
    private JSplitPane splitPane;  // Novo: Divisor para texto + gráfico
    private JPanel panelGrafico;   // Painel para o gráfico

    public MainGUI() {
        try {
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        } catch (Exception e) {
            e.printStackTrace();
        }
        inicializarComponentes();
    }

    private void inicializarComponentes() {
        setTitle("Simulador de Algoritmos de Substituição de Páginas");
        setSize(800, 700);  // Tamanho default amplo
        setMinimumSize(new Dimension(600, 500));  // Mínimo responsivo
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);  // Centraliza na tela

        // Painel principal com padding e layout flexível
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));  // Espaçamento externo
        mainPanel.setBackground(new Color(248, 249, 250));  // Fundo claro moderno

        // Header (Título)
        JLabel lblTitle = new JLabel("Simulador de Memória Virtual", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));  // Fonte moderna
        lblTitle.setForeground(new Color(52, 73, 94));  // Azul escuro
        mainPanel.add(lblTitle, BorderLayout.NORTH);

        // Painel de Inputs (parte superior)
        JPanel panelInputs = criarPanelInputs();
        mainPanel.add(panelInputs, BorderLayout.NORTH);

        // Novo: Painel de Resultados com SplitPane (texto acima, gráfico abaixo)
        JPanel panelResults = criarPanelResults();
        mainPanel.add(panelResults, BorderLayout.CENTER);  // Expande para preencher

        add(mainPanel);

        // Torna visível e ajusta (garante layout pronto)
        setVisible(true);
        pack();  // Ajusta inicial
    }

    private JPanel criarPanelResults() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200), 1));  // Borda sutil

        // Label de resultados
        JLabel lblResults = new JLabel("Resultados:", SwingConstants.LEFT);
        lblResults.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblResults.setForeground(new Color(52, 73, 94));
        lblResults.setBorder(new EmptyBorder(10, 0, 5, 0));  // Padding top
        panel.add(lblResults, BorderLayout.NORTH);

        // Área de texto (com scroll, altura flexível)
        txtResultado = new JTextArea(5, 50);
        txtResultado.setEditable(false);
        txtResultado.setFont(new Font("Consolas", Font.PLAIN, 12));  // Fonte mono
        txtResultado.setBackground(new Color(245, 245, 245));  // Fundo claro
        txtResultado.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        JScrollPane scrollTexto = new JScrollPane(txtResultado);
        scrollTexto.setPreferredSize(new Dimension(0, 150));  // Altura fixa para texto

        // Painel para gráfico
        panelGrafico = new JPanel(new BorderLayout());
        panelGrafico.setPreferredSize(new Dimension(0, 300));  // Altura fixa para gráfico
        panelGrafico.setBorder(BorderFactory.createTitledBorder("Gráfico de Comparação"));
        panelGrafico.setBackground(Color.WHITE);
        panelGrafico.setVisible(false);

        // JSplitPane: Divide texto (top) e gráfico (bottom), com proporção 40/60
        splitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT, scrollTexto, panelGrafico);
        splitPane.setResizeWeight(0.4);  // 40% para texto, 60% para gráfico
        splitPane.setBorder(BorderFactory.createEmptyBorder());
        splitPane.setOneTouchExpandable(true);  // Barra arrastável
        panel.add(splitPane, BorderLayout.CENTER);

        return panel;
    }

    private JPanel criarPanelInputs() {
        JPanel panel = new JPanel(new GridBagLayout());  // Layout grid para alinhamento
        panel.setBackground(new Color(248, 249, 250));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);  // Espaçamento entre componentes
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;  // Campos expandidos

        // Label e campo para sequência
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 1; gbc.fill = GridBagConstraints.NONE;
        JLabel lblSeq = new JLabel("Sequência de páginas (ex: 1,2,3,4):");
        lblSeq.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblSeq.setForeground(new Color(89, 89, 89));
        panel.add(lblSeq, gbc);

        gbc.gridx = 1; gbc.gridy = 0; gbc.gridwidth = 2; gbc.fill = GridBagConstraints.HORIZONTAL;
        txtSequencia = new JTextField(25);  // Aumentado para sequências longas
        txtSequencia.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        txtSequencia.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)));  // Bordas suaves
        panel.add(txtSequencia, gbc);

        // Label e campo para frames
        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 1; gbc.fill = GridBagConstraints.NONE;
        JLabel lblFrames = new JLabel("Número de frames:");
        lblFrames.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblFrames.setForeground(new Color(89, 89, 89));
        panel.add(lblFrames, gbc);

        gbc.gridx = 1; gbc.gridy = 1; gbc.gridwidth = 1; gbc.fill = GridBagConstraints.HORIZONTAL;
        txtFrames = new JTextField("3", 5);
        txtFrames.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        txtFrames.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)));
        panel.add(txtFrames, gbc);

        // Botão Simular (alinhado à direita)
        gbc.gridx = 2; gbc.gridy = 1; gbc.gridwidth = 1; gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.EAST;
        btnSimular = new JButton("Simular");
        btnSimular.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnSimular.setBackground(new Color(41, 128, 185));  // Azul moderno
        btnSimular.setForeground(Color.WHITE);
        btnSimular.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
        btnSimular.setFocusPainted(false);  // Remove foco feio

        // Hover effect para modernidade
        btnSimular.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                btnSimular.setBackground(new Color(52, 152, 219));  // Mais claro no hover
            }

            @Override
            public void mouseExited(MouseEvent e) {
                btnSimular.setBackground(new Color(41, 128, 185));
            }
        });

        panel.add(btnSimular, gbc);

        return panel;
    }

    // Método atualizado: Mostra o gráfico com ajuste atrasado (pós-render)
    public void mostrarGrafico(ChartPanel grafico) {
        SwingUtilities.invokeLater(() -> {  // Atrasa para layout estar pronto
            panelGrafico.removeAll();
            panelGrafico.add(grafico, BorderLayout.CENTER);

            // Ajusta tamanho do gráfico à largura atual da janela
            Dimension tamanho = new Dimension(getWidth() - 80, 250);  // Largura cheia - padding, altura fixa
            grafico.setPreferredSize(tamanho);
            grafico.setMaximumSize(new Dimension(Integer.MAX_VALUE, 300));  // Limita altura max

            panelGrafico.setVisible(true);
            splitPane.setBottomComponent(panelGrafico);  // Re-insere no split
            revalidate();
            repaint();
            pack();  // Ajusta janela se necessário
        });
    }

    // Getters e métodos (iguais ao anterior)
    public JButton getBtnSimular() {
        return btnSimular;
    }

    public void atualizarResultados(String mensagem) {
        txtResultado.setText(mensagem);
        txtResultado.setCaretPosition(0);  // Scroll para o topo
    }

    public String getSequencia() {
        return txtSequencia.getText();
    }

    public int getNumFrames() {
        try {
            return Integer.parseInt(txtFrames.getText());
        } catch (NumberFormatException e) {
            return 3;
        }
    }

    public void adicionarListenerSimular(ActionListener listener) {
        btnSimular.addActionListener(listener);
    }
}
