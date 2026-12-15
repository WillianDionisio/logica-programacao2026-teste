public class TesteFolha {
    public static void main(String[] args) {

        Funcionario[] equipe = new Funcionario[3];
        equipe[0] = new Funcionario("Rita", "333.444.555-66", 3000.0);
        equipe[1] = new Gerente("Marcos", "111.222.333-44", 5000.0, "Financeiro");
        equipe[2] = new Assistente("Julia", "555.666.777-88", 2500.0, 300.0);

        System.out.println("=== Folha após o reajuste ===");

        for (Funcionario funcionario : equipe) {
            funcionario.aumentarSalario(10.0);
            funcionario.exibirDados();

        }

    }

}
