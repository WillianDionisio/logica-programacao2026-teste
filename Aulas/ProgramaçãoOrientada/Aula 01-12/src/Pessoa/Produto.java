package Pessoa;

public class Produto {
   // atributos
    private String nome;
    private double preco;
    private int quantidade;

    // construtor 1
    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = 0;
    }

    // construtor 2
    public Produto(String nome, double preco, int quantidadeInicial){
        this(nome, preco);
        adicionarEstoque(quantidadeInicial);

    }
     
    //Metodos
    //Getters
    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public int getQuantidade() {
        return quantidade;
    }

    //Setter
     public void setPreco(double preco) {
        if(preco <= 0){
            System.out.println("Preço precisa ser maior do que zero.");
            return;
        }

        this.preco = preco;
    }


    public void adicionarEstoque(int qtd) {
        if (qtd <= 0) {
            System.out.println("Quantidade inválida.");
            return;
        }
        quantidade += qtd;
    }

    public double calcularValorTotal() {
        return preco * quantidade;
    }

    public void exibir() {
        System.out.printf("%s | R$ %.2f | %d un.%n", nome, preco, quantidade);
    }

    public void removerEstoque(int qtd) {
        if (qtd <= 0) {
            System.out.println("Quantidade inválida.");
            return;
        }
        if (qtd > quantidade) {
            System.out.println("Estoque insuficiente.");
            return;
        }
        quantidade -= qtd;
    }

    // desafio
    public void aplicarDesconto(double percentual) {
        if (percentual <= 0 || percentual > 50) {
            System.out.println("Percentual de desconto inválido.");
            return;
        }
        preco -= preco * percentual / 100;
    }    

    
}





