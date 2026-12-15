import java.util.Scanner;

public class Potencia {
     
    public static int potencia(int base, int expoente) {
        if (expoente == 0) {
            return 1;
        } else {
            return base * potencia(base, expoente - 1);
        }
    }
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        System.out.print("Digite a base: ");
        int base = ler.nextInt();
        System.out.print("Digite o expoente: ");
        int expoente = ler.nextInt();
        System.out.println("Potência " + base + " ^ " + expoente + " = " + potencia(base, expoente));
    }
}
