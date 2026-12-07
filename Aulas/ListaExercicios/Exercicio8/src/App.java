import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Livro[] livros = {
            new Livro("Dom Casmurro", "Machado de Assis", 35.90),
            new Livro("Java: Como Programar", "Deitel", 289.00),
            new Livro("O Cortiço", "Aluísio Azevedo", 29.90),
            new Livro("Memórias Póstumas de Brás Cubas", "Machado de Assis", 42.50),
            new Livro("Lógica de Programação", "Forbellone", 89.90)
        };

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Digite o nome do autor: ");
            String autor = scanner.nextLine();
            System.out.println(autor + ": " + contarPorAutor(livros, autor) + " livro(s)");
        }
    }

    static int contarPorAutor(Livro[] livros, String autor) {
        int quantidade = 0;
        for (Livro livro : livros) {
            if (autor.equalsIgnoreCase(livro.getAutor())) {
                quantidade++;
            }
        }
        return quantidade;
    }
}
