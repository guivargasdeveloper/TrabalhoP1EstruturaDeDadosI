public class BubbleSort {
    public static void sort(int[] vetor) {
        int n = vetor.length;
        int trocas = 0, comparacoes = 0;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                comparacoes++;
                if (vetor[j] > vetor[j + 1]) {
                    int temp = vetor[j];
                    vetor[j] = vetor[j + 1];
                    vetor[j + 1] = temp;
                    trocas++;
                }
            }
            imprimirPasso(vetor, i + 1);
        }
        System.out.println("Comparações: " + comparacoes + " | Trocas: " + trocas);
    }

    static void imprimirPasso(int[] v, int p) {
        System.out.print("Passo " + p + ": ");
        for (int x : v) System.out.print(x + " ");
        System.out.println();
    }
}
