public class Moto extends Veiculo {

    private static final double valorPedagio = 5.00;

    public Moto (String placa){
        super(placa);
    }
    
    @Override
    public double calcularPedagio(){
        return valorPedagio;
    }
    
}
