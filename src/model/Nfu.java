package model;

import java.util.*;

/**
 * Model: Algoritmo NFU (Not Frequently Used) - Baseado em frequência de uso.
 * Mantém contadores; substitui o menor.
 */
public class Nfu {
    /**
     * Simula o NFU e retorna o número de faltas.
     */
    public static int simular(int[] refs, int frames) {
        if (refs.length == 0) return 0;

        Map<Integer, Integer> frequencia = new HashMap<>();  // Página -> contador de uso
        List<Integer> memoria = new ArrayList<>();  // Lista de páginas na memória (para ordem se empate)
        int faltas = 0;

        for (int pagina : refs) {
            if (!frequencia.containsKey(pagina)) {
                frequencia.put(pagina, 0);  // Inicializa contador
            }

            if (!memoria.contains(pagina)) {
                faltas++;  // Falta de página

                if (memoria.size() == frames) {
                    // Remove a página com menor frequência (menor contador)
                    int paginaASubstituir = encontrarMenorFrequencia(memoria, frequencia);
                    memoria.remove(Integer.valueOf(paginaASubstituir));
                    frequencia.remove(paginaASubstituir);  // Remove contador antigo
                }
                memoria.add(pagina);
            } else {
                // Incrementa frequência se já na memória
                frequencia.put(pagina, frequencia.get(pagina) + 1);
            }
        }
        return faltas;
    }

    /**
     * Encontra a página na memória com menor contador (empate: primeira na lista).
     */
    private static int encontrarMenorFrequencia(List<Integer> memoria, Map<Integer, Integer> frequencia) {
        int minFreq = Integer.MAX_VALUE;
        int paginaMin = -1;

        for (int pagina : memoria) {
            int freq = frequencia.getOrDefault(pagina, 0);
            if (freq < minFreq) {
                minFreq = freq;
                paginaMin = pagina;
            }
        }
        return paginaMin;
    }
}
