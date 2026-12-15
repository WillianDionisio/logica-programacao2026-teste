public class PessoaJuridica extends Contribuinte {
    private String cnpj;

    public PessoaJuridica(String nome, double rendimentos, String cnpj) {
        super(nome, rendimentos);
        this.cnpj = cnpj;
    }

    @Override
    public double calcularImposto() {
        return rendimentos * 0.15;
    }

    @Override
    public String toString() {
        return super.toString() + " [cnpj=" + cnpj + "]";
    }
}
