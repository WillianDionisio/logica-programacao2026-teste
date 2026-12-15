package produto;

public class produto {
    private String nome;
    private double preco;
    private int quantidade;

    // construtor 1 - nome, preco
    public produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = 0;
    }

    //construtor 2 - nome, preco e quantidade inicial
    public produto(String nome, double preco, int quantidadeInicial) {
        this.nome = nome;
        this.preco = preco;
        adicionarEstoque(quantidadeInicial);

    }

    public String getNome() {
        return nome;
    }
    public double getPreco() {
        return preco;
    }
    public int getQuantidade() {
        return quantidade;
    }
    public void setPreco(double preco) {
        if (preco <= 0) {
            System.out.println("Preço inválido. Por favor, informe um valor positivo.");
        }
        this.preco = preco;
    }
    public void adicionarEstoque(int quantidade) {
        this.quantidade += quantidade;
    }

    public void exibir() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'exibir'");
    }
}
