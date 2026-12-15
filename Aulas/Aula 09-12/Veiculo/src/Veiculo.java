public class Veiculo {
    
    private String placa;

    public Veiculo(String placa){
        this.placa = placa;
    }

    public double calcularPedagio(){
        return 0.0;
    }
    public String getPlaca(){
        return placa;
    }

    @Override
    public String toString(){
        return String.format("Placa: %s | Pedágio: R$ %.2f", placa, calcularPedagio());
    }
}
