import java.util.Scanner;

public class JogoCartas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] cartas = new int[7];
        int opcao;

        do {
            System.out.println("\n--- MENU DE ORDENAÇÃO ---");
            System.out.println("1 - Inserir valores das 7 cartas");
            System.out.println("2 - Método BubbleSort");
            System.out.println("3 - Método SelectionSort");
            System.out.println("4 - Método InsertionSort");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    for (int i = 0; i < 7; i++) {
                        System.out.print("Carta " + (i + 1) + ": ");
                        cartas[i] = sc.nextInt();
                    }
                    break;
                case 2:
                    BubbleSort.sort(cartas.clone());
                    break;
                case 3:
                    SelectionSort.sort(cartas.clone());
                    break;
                case 4:
                    InsertionSort.sort(cartas.clone());
                    break;
            }
        } while (opcao != 0);
    }
}
