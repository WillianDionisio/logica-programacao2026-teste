import java.util.Locale;

public class App {
    public static void main(String[] args) {
        Livro[] livros = {
            new Livro("Java: Como Programar", 289.00),
            new Livro("O Cortiço", 29.90),
            new Livro("Dom Casmurro", 35.90),
            new Livro("Memórias Póstumas de Brás Cubas", 42.50),
            new Livro("Lógica de Programação", 89.90)
        };

        Livro maisCaro = livros[0];
        Livro maisBarato = livros[0];

        for (int i = 1; i < livros.length; i++) {
            if (livros[i].getPreco() > maisCaro.getPreco()) {
                maisCaro = livros[i];
            }
            if (livros[i].getPreco() < maisBarato.getPreco()) {
                maisBarato = livros[i];
            }
        }

        System.out.printf(
            Locale.forLanguageTag("pt-BR"),
            "Mais caro: %s (R$ %.2f)%n",
            maisCaro.getTitulo(),
            maisCaro.getPreco()
        );
        System.out.printf(
            Locale.forLanguageTag("pt-BR"),
            "Mais barato: %s (R$ %.2f)%n",
            maisBarato.getTitulo(),
            maisBarato.getPreco()
        );
    }
}
