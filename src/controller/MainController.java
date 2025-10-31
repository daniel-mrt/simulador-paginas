package controller;

import model.Simulator;
import view.MainGUI;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.data.category.DefaultCategoryDataset;

import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Map;

/**
 * Controller: Escuta a View, chama o Model e atualiza a View.
 */
public class MainController {
    private MainGUI view;
    private Simulator model;

    public MainController(MainGUI view) {
        this.view = view;
        this.model = new Simulator();
        inicializarListeners();
    }

    private void inicializarListeners() {
        view.adicionarListenerSimular(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                simular();  // Chama a simulação quando botão é clicado
            }
        });
    }

    private void simular() {
        try {
            String sequenciaStr = view.getSequencia();
            if (sequenciaStr.isEmpty()) {
                view.atualizarResultados("Erro: Digite a sequência de páginas.");
                return;
            }

            int[] refs = Simulator.stringParaRefs(sequenciaStr);
            int frames = view.getNumFrames();

            // Chama o Model para todos os resultados
            Map<String, Integer> resultados = model.simularTodos(refs, frames);

            // Monta resultado de texto
            StringBuilder texto = new StringBuilder("Resultados da Simulação:\n\n");
            for (Map.Entry<String, Integer> entry : resultados.entrySet()) {
                texto.append(entry.getKey()).append(" - ").append(entry.getValue()).append(" faltas de página\n");
            }
            view.atualizarResultados(texto.toString());

            // Cria gráfico de barras para comparação (sem tamanho aqui – View cuida)
            DefaultCategoryDataset dataset = new DefaultCategoryDataset();
            for (Map.Entry<String, Integer> entry : resultados.entrySet()) {
                dataset.addValue(entry.getValue(), "Faltas", entry.getKey());
            }
            JFreeChart barChart = ChartFactory.createBarChart(
                "Comparação de Desempenho dos Algoritmos",
                "Algoritmo",  // Eixo X
                "Número de Faltas de Página",  // Eixo Y
                dataset,
                PlotOrientation.VERTICAL,
                true, true, false
            );
            barChart.getCategoryPlot().setRangeGridlinePaint(java.awt.Color.LIGHT_GRAY);  // Linhas suaves

            ChartPanel chartPanel = new ChartPanel(barChart);
            chartPanel.setPreferredSize(new Dimension(600, 250));  // Tamanho base – View ajusta
            chartPanel.setFillZoomRectangle(true);  // Redimensiona bem

            // Envia gráfico para View (ela ajusta o tamanho)
            view.mostrarGrafico(chartPanel);

        } catch (Exception ex) {
            view.atualizarResultados("Erro na simulação: " + ex.getMessage());
        }
    }
}
