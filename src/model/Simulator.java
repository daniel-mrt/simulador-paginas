package model;

import java.util.HashMap;
import java.util.Map;

// import java.util.Arrays;

/**
 * Model: Gerencia a simulação dos algoritmos.
 * Recebe a sequência de páginas e frames, chama os algoritmos e retorna resultados.
 */
public class Simulator {
    /**
     * Calcula faltas para FIFO.
     * @param refs Sequência de referências de páginas.
     * @param frames Número de frames na memória.
     * @return Número de faltas de página.
     */
    public int calcularFaltasFifo(int[] refs, int frames) {
        return Fifo.simular(refs, frames);
    }

    /**
     * Calcula faltas para LRU.
     * @param refs Sequência de referências de páginas.
     * @param frames Número de frames na memória.
     * @return Número de faltas de página.
     */
    public int calcularFaltasLru(int[] refs, int frames) {
        return Lru.simular(refs, frames);
    }

    /**
     * Calcula faltas para Ótimo.
     * @param refs Sequência de referências de páginas.
     * @param frames Número de frames na memória.
     * @return Número de faltas de página.
     */
    public int calcularFaltasOptimal(int[] refs, int frames) {
        return Optimal.simular(refs, frames);
    }

    /**
     * Calcula faltas para NFU.
     * @param refs Sequência de referências de páginas.
     * @param frames Número de frames na memória.
     * @return Número de faltas de página.
     */
    public int calcularFaltasNfu(int[] refs, int frames) {
        return Nfu.simular(refs, frames);
    }

    /**
     * Converte string para array de int (utilitário para o Model).
     * @param refs Sequência de referências de páginas.
     * @param frames Número de frames na memória.
     * @return Número de faltas de página.
     */
    public static int[] stringParaRefs(String sequencia) {
        String[] partes = sequencia.split(",");
        int[] refs = new int[partes.length];
        for (int i = 0; i < partes.length; i++) {
            refs[i] = Integer.parseInt(partes[i].trim());
        }
        return refs;
    }

    /**
     * Simula todos os algoritmos e retorna um Map com os resultados.
     * Útil para gráficos de comparação.
     */
    public Map<String, Integer> simularTodos(int[] refs, int frames) {
        Map<String, Integer> resultados = new HashMap<>();
        resultados.put("FIFO", calcularFaltasFifo(refs, frames));
        resultados.put("LRU", calcularFaltasLru(refs, frames));
        resultados.put("Ótimo", calcularFaltasOptimal(refs, frames));
        resultados.put("NFU", calcularFaltasNfu(refs, frames));
        return resultados;
    }
}
