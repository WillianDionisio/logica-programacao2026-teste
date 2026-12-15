import java.util.Scanner;
public class SomaRecursiva {
    public static int soma(int n) {
        if (n == 0) {
            return 0;
        } else {
            return n + soma(n - 1);
        }
    }
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        System.out.print("Digite o número desejado: ");
        int n = ler.nextInt();
        System.out.println("Soma(" + n + ") = " + soma(n));
    }
}
 