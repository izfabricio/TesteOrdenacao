package view;

import controller.Ordec;

public class Principal{
    public static void main(String[] args) {
        Ordec ordenacao = new Ordec();

        int[] vetorOriginal = new int[1500];
        for (int i = 0; i < vetorOriginal.length; i++) {
            vetorOriginal[i] = vetorOriginal.length - 1 - i;
        }

        int[] vetorBubble = vetorOriginal.clone();
        int[] vetorMerge  = vetorOriginal.clone();
        int[] vetorQuick  = vetorOriginal.clone();

        long inicio = System.nanoTime();
        ordenacao.bubble(vetorBubble);
        long fim = System.nanoTime();
        double tempoBubble = (fim - inicio) / 1_000_000_000.0;

        inicio = System.nanoTime();
        ordenacao.merge(vetorMerge);
        fim = System.nanoTime();
        double tempoMerge = (fim - inicio) / 1_000_000_000.0;

        inicio = System.nanoTime();
        ordenacao.quick(vetorQuick);
        fim = System.nanoTime();
        double tempoQuick = (fim - inicio) / 1_000_000_000.0;

        System.out.println("Tempo de execução dos algoritmos (em segundos):");
        System.out.println("Bubble Sort: " + tempoBubble + " s");
        System.out.println("Merge Sort : " + tempoMerge + " s");
        System.out.println("Quick Sort : " + tempoQuick + " s");
    }
}