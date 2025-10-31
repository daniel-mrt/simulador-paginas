package model;

import java.util.*;

/**
 * Model: Algoritmo Ótimo (Optimal) - Substitui a página usada mais tarde no futuro.
 */
public class Optimal {
    /**
     * Simula o Ótimo e retorna o número de faltas.
     * Para cada falta, olha o futuro para decidir substituição.
     */
    public static int simular(int[] refs, int frames) {
        if (refs.length == 0) return 0;

        Set<Integer> memoria = new HashSet<>();  // Conjunto para páginas na memória
        int faltas = 0;
        int proximoIndex = 0;  // Índice atual na sequência

        while (proximoIndex < refs.length) {
            int pagina = refs[proximoIndex];

            if (!memoria.contains(pagina)) {
                faltas++;  // Falta de página

                if (memoria.size() == frames) {
                    // Encontra a página a substituir: a que será usada mais tarde
                    int paginaASubstituir = encontrarPaginaMaisTardia(memoria, refs, proximoIndex);
                    memoria.remove(paginaASubstituir);
                }
                memoria.add(pagina);
            }

            proximoIndex++;
        }
        return faltas;
    }

    /**
     * Encontra a página na memória que será referenciada mais tarde (ou nunca).
     * Retorna a com o maior próximo índice (mais tardio).
     */
    private static int encontrarPaginaMaisTardia(Set<Integer> memoria, int[] refs, int indexAtual) {
        Map<Integer, Integer> proximoUso = new HashMap<>();  // Página -> próximo índice de uso

        for (int pagina : memoria) {
            proximoUso.put(pagina, Integer.MAX_VALUE);  // Default: nunca usado
        }

        // Varre o futuro para cada página (só o primeiro uso)
        for (int i = indexAtual; i < refs.length; i++) {
            int paginaRef = refs[i];
            if (memoria.contains(paginaRef) && proximoUso.get(paginaRef) == Integer.MAX_VALUE) {
                proximoUso.put(paginaRef, i);  // Primeiro uso futuro
                if (proximoUso.values().stream().filter(v -> v != Integer.MAX_VALUE).count() == memoria.size()) {
                    break;  // Otimização: se todos foram encontrados, para
                }
            }
        }

        // Pega a com maior valor (mais tardia ou nunca)
        return Collections.max(proximoUso.entrySet(), Map.Entry.comparingByValue()).getKey();
    }
}
