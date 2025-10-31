package model;

import java.util.LinkedList;

/**
 * Model: Algoritmo LRU (Least Recently Used).
 */
public class Lru {
    /**
     * Simula o LRU e retorna o número de faltas.
     */
    public static int simular(int[] refs, int frames) {
        LinkedList<Integer> memoria = new LinkedList<>();  // Lista ligada: menos recente no início
        int faltas = 0;
        for (Integer pagina : refs) {
            if (memoria.contains(pagina)) {
                // Já existe: move para o final (mais recente)
                memoria.remove(pagina);
                memoria.addLast(pagina);
            } else {
                faltas++;  // Falta de página
                if (memoria.size() == frames) {
                    memoria.removeFirst();  // Remove o menos recente
                }
                memoria.addLast(pagina);  // Adiciona como mais recente
            }
        }
        return faltas;
    }
}
