public class InsertionSort {
    public static void sort(int[] vetor) {
        int n = vetor.length;
        int trocas = 0, comparacoes = 0;
        for (int i = 1; i < n; i++) {
            int chave = vetor[i];
            int j = i - 1;
            while (j >= 0 && vetor[j] > chave) {
                comparacoes++;
                vetor[j + 1] = vetor[j];
                j--;
                trocas++;
            }
            vetor[j + 1] = chave;
            BubbleSort.imprimirPasso(vetor, i);
        }
        System.out.println("Comparações: " + comparacoes + " | Movimentações: " + trocas);
    }
}
