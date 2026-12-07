public class Estoque {
    public static void main(String[] args) {
        Produto[] produtos = {
            new Produto("Caneta", 2.50, 40),
            new Produto("Caderno", 18.90, 7),
            new Produto("Borracha", 1.20, 15),
            new Produto("Lápis", 1.50, 30)
        };

        int total = 0;
        Produto maiorEstoque = produtos[0];

        for (Produto produto : produtos) {
            total += produto.getQuantidade();
            if (produto.getQuantidade() > maiorEstoque.getQuantidade()) {
                maiorEstoque = produto;
            }
        }

        double media = (double) total / produtos.length;

        System.out.println("Total de unidades: " + total);
        System.out.println("Média por produto: " + media);
        System.out.println(
            "Maior estoque: " + maiorEstoque.getNome()
                + " (" + maiorEstoque.getQuantidade() + " un.)"
        );
    }
}
