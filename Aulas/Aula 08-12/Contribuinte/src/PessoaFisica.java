public class PessoaFisica extends Contribuinte {

    private String cpf;

    public PessoaFisica(String nome, double rendimentos, String cpf) {
        super(nome, rendimentos);
        this.cpf = cpf;

    }

    @Override
    public double calcularImposto() {

        return rendimentos * 0.12;
    }

    @Override
    public String toString() {
        return super.toString() + " [cpf=" + cpf + "]";
    }
}