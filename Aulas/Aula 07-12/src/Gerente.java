public class Gerente extends Funcionario {

    private String setor;

    public Gerente(String nome, String cpf, double salario, String setor) {
        super(nome, cpf, salario);
        this.setor = setor;
    }

    void aumentarSalario(double percentual) {
        salario += 200.0;
    }

    public String getSetor() {
       return setor;
    }

}
