import java.util.Arrays;

public class OrdenacaoNum {
    public static void main(String[] args) {
        int[] numeros = {42, 7, 19, 3, 25};

        System.out.println("Antes: " + formatarVetor(numeros));
        bubbleSort(numeros);
        System.out.println("Depois: " + formatarVetor(numeros));
    }

    private static void bubbleSort(int[] numeros) {
        for (int i = 0; i < numeros.length - 1; i++) {
            for (int j = 0; j < numeros.length - 1 - i; j++) {
                if (numeros[j] > numeros[j + 1]) {
                    int temporario = numeros[j];
                    numeros[j] = numeros[j + 1];
                    numeros[j + 1] = temporario;
                }
            }
        }
    }

    private static String formatarVetor(int[] numeros) {
        return Arrays.toString(numeros).replaceAll("[\\[\\],]", "");
    }
}
