import java.util.Locale;

public class CaroBarato {
    public static void main(String[] args) {
        Livro[] livros = {
            new Livro("Dom Casmurro", 35.90),
            new Livro("Java: Como Programar", 289.00),
            new Livro("O Cortiço", 29.90),
            new Livro("Memórias Póstumas de Brás Cubas", 42.50),
            new Livro("Lógica de Programação", 89.90)
        };

        ordenarPorPreco(livros);

        for (Livro livro : livros) {
            System.out.printf(
                Locale.forLanguageTag("pt-BR"),
                "%s | R$ %.2f%n",
                livro.getTitulo(),
                livro.getPreco()
            );
        }
    }

    private static void ordenarPorPreco(Livro[] livros) {
        for (int i = 0; i < livros.length - 1; i++) {
            for (int j = 0; j < livros.length - 1 - i; j++) {
                if (livros[j].getPreco() > livros[j + 1].getPreco()) {
                    Livro temporario = livros[j];
                    livros[j] = livros[j + 1];
                    livros[j + 1] = temporario;
                }
            }
        }
    }

    private static class Livro {
        private final String titulo;
        private final double preco;

        private Livro(String titulo, double preco) {
            this.titulo = titulo;
            this.preco = preco;
        }

        private String getTitulo() {
            return titulo;
        }

        private double getPreco() {
            return preco;
        }
    }
}
