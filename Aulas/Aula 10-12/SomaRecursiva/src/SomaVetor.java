import java.util.Scanner;
public class SomaVetor {
    
    public static int somaVetor(int[] vetor, int indice) {
        if (indice == 0) {
            return vetor[0];
        } else {
            return vetor[indice] + somaVetor(vetor, indice - 1);
        }
    }

    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        System.out.print("Digite o tamanho do vetor: ");
        int tamanho = ler.nextInt();
        int[] vetor = new int[tamanho];
        for (int i = 0; i < tamanho; i++) {
            System.out.print("Digite o elemento " + (i + 1) + ": ");
            vetor[i] = ler.nextInt();
        }
        System.out.println("Soma do vetor: " + somaVetor(vetor, tamanho - 1));
    }
}
