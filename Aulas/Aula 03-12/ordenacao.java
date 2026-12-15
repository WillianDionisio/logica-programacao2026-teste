public class ordenacao {

    public static void main(String[] args) {
        double[] notas = { 7.5, 9.0, 4.5, 8.0, 6.0 };
        System.out.print("Antes da ordenação: ");
        for (int i = 0; i < notas.length; i++) {
            System.out.print(notas[i] + " - ");
        }
        System.out.println();
        for (int i = 0; i < notas.length; i++) {
            for (int j = 0; j < notas.length - 1; j++) {
                if (notas[j] > notas[j + 1]) {
                    double aux = notas[j];
                    notas[j] = notas[j + 1];
                    notas[j + 1] = aux;
                }
            }
        }
        System.out.print("Depois da ordenação crescente:");
        for (int i = 0; i < notas.length; i++) {
            System.out.print(notas[i] + " - ");
        }
        System.out.println();
        System.out.print("Depois da ordenação decrescente:");
        for (int i = notas.length - 1; i >= 0; i--) {
            System.out.print(notas[i] + " - ");
        }
        System.out.println();
    }
}