package produto;

import Pessoa.Produto;

public class MainProduto {

    public static void main(String[] args) throws Exception {

        Produto caneta = new Produto("Caneta Bic", 2.50);
        Produto caneta2 = new Produto("Caneta Pilot", 5.50, 10);
        Produto borracha = new Produto("Borracha Mercur", 1.20, -5);

        caneta2.setPreco(0);

        caneta.exibir();
        caneta2.exibir();
        borracha.exibir();
    }
}