import java.util.Locale;

public class Livro {
    private final String titulo;
    private final String autor;
    private final double preco;

    public Livro(String titulo, String autor, double preco) {
        this.titulo = titulo;
        this.autor = autor;
        this.preco = preco;
    }

    public double getPreco() {
        return preco;
    }

    public static void main(String[] args) {
        Livro[] livros = {
            new Livro("Dom Casmurro", "Machado de Assis", 35.90),
            new Livro("Java: Como Programar", "Deitel", 289.00),
            new Livro("O Cortiço", "Aluísio Azevedo", 29.90),
            new Livro("Memórias Póstumas de Brás Cubas", "Machado de Assis", 42.50),
            new Livro("Lógica de Programação", "Forbellone", 89.90)
        };

        int quantidade = 0;
        for (Livro livro : livros) {
            if (livro.getPreco() > 50.00) {
                quantidade++;
            }
        }

        System.out.printf(
            Locale.forLanguageTag("pt-BR"),
            "Livros acima de R$ 50,00: %d%n",
            quantidade
        );
    }
}
