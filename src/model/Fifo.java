package model;

import java.util.LinkedList;
import java.util.Queue;

/**
 * Model: Algoritmo FIFO (First In, First Out).
 */
public class Fifo {
    /**
     * Simula o FIFO e retorna o número de faltas.
     */
    public static int simular(int[] refs, int frames) {
        Queue<Integer> memoria = new LinkedList<>();  // Fila para ordem de chegada
        int faltas = 0;
        for (int pagina : refs) {
            if (!memoria.contains(pagina)) {
                faltas++;  // Falta de página
                if (memoria.size() == frames) {
                    memoria.poll();  // Remove o mais antigo (início da fila)
                }
                memoria.add(pagina);  // Adiciona no final
            }
        }
        return faltas;
    }
}
