public class TesteFuncionario {
    public static void main(String[] args) {
         
        Gerente gerente = new Gerente("João", "123.456.789-00", 5000.0, "Financeiro");

        Assistente assistente = new Assistente("Maria", "987.654.321-00", 3000.0, 500.0);

        System.out.println("===Gerente===");
        gerente.exibirDados();
        System.out.println("Setor: " + gerente.getSetor());

        System.out.println("===Assistente===");
        assistente.exibirDados();
        System.out.println("Adicional: " + assistente.getAdicional());
    }
    
}
