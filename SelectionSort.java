public class SelectionSort {
    public static void sort(int[] vetor) {
        int n = vetor.length;
        int trocas = 0, comparacoes = 0;
        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                comparacoes++;
                if (vetor[j] < vetor[minIdx]) minIdx = j;
            }
            int temp = vetor[minIdx];
            vetor[minIdx] = vetor[i];
            vetor[i] = temp;
            trocas++;
            BubbleSort.imprimirPasso(vetor, i + 1);
        }
        System.out.println("Comparações: " + comparacoes + " | Trocas: " + trocas);
    }
    // Método imprimirPasso idêntico ao anterior
}
