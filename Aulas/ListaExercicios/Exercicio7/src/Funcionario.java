import java.util.Locale;

public class Funcionario {
    private final String nome;
    private double salario;

    public Funcionario(String nome, double salario) {
        this.nome = nome;
        this.salario = salario;
    }

    public String getNome() {
        return nome;
    }

    public double getSalario() {
        return salario;
    }

    public void aplicarAumento(double percentual) {
        if (percentual <= 0 || percentual > 30) {
            System.out.println("Percentual inválido.");
            return;
        }

        salario += salario * percentual / 100;
    }

    public static void main(String[] args) {
        Funcionario[] funcionarios = {
            new Funcionario("Ricardo", 2500),
            new Funcionario("Tereza", 3200),
            new Funcionario("Josué", 4100),
            new Funcionario("Marlene", 1800)
        };

        funcionarios[0].aplicarAumento(40);

        for (Funcionario funcionario : funcionarios) {
            double salarioAntes = funcionario.getSalario();
            funcionario.aplicarAumento(10);
            System.out.printf(
                Locale.forLanguageTag("pt-BR"),
                "%s | R$ %.2f --> R$ %.2f%n",
                funcionario.getNome(),
                salarioAntes,
                funcionario.getSalario()
            );
        }
    }
}
