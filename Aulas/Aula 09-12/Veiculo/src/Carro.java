public class Carro extends Veiculo{

    private static final double valorPedagio = 10.00;

    public Carro (String placa){
        super(placa);
    }
    
    @Override
    public double calcularPedagio(){
        return valorPedagio;
    }
}
