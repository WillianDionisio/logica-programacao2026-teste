public class Contribuinte {
    
    //Atributos
    private String nome;
    protected double rendimentos;

    //Construtor
    public Contribuinte(String nome, double rendimentos){
        this.nome = nome;
        this.rendimentos = rendimentos;
    }

    //Metodos
    public double calcularImposto(){
        return 0.0;
    }

    public String getNome() {
        return nome;
    }

    public double getRendimentos() {
        return rendimentos;
    }

    @Override
    public String toString() {
        return "Contribuinte [nome=" + nome + ", rendimentos=" + rendimentos + "]";
    }

    


}