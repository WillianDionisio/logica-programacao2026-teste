public class TesteImposto {
     
    public static void main(String[] args) {
        PessoaFisica pf = new PessoaFisica("João", 50000.0, "123.456.789-00");
        PessoaJuridica pj = new PessoaJuridica("Padaria Imperial", 200000.0, "12.345.678/0001-20");
        System.out.println(pf);
        System.out.printf("Imposto a pagar: %.2f%n", pf.calcularImposto());
        System.out.println(pj);
        System.out.printf("Imposto a pagar: %.2f%n", pj.calcularImposto());
    }
}
