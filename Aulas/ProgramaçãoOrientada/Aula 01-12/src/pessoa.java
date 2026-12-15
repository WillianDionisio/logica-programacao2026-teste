public class pessoa {
    private String nome;
    private int idade;
    private String email;

    // construtor 1 - nome, idade e email
    public pessoa(String nome, int idade, String email) {
        this.nome = nome;
        this.idade = idade;
        this.email = email;
    }

    // construtor 2 - nome e idade
    public pessoa(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
        this.email = "email não informado";
    }

    // construtor 3 - nome
    public pessoa(String nome) {
        this.nome = nome;
        this.idade = 0;
        this.email = "email não informado";
    }

    public void exibir() {
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
        System.out.println("Email: " + email);
        System.out.println("  ");
    }

    static void apresentar(String nome) {
        System.out.println("Boa noite, eu sou " + nome);
    }

}

static void apresentar(String nome, int idade, String email) {
    System.out.println("Boa noite, eu sou " + nome + ", tenho " + idade + " anos e meu email para contato é " + email);
}
