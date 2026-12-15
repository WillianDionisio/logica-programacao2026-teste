public class Caminhao extends Veiculo {

    private static final double valorPorEixo = 8.00;
    private int eixos;

    public Caminhao(String placa, int eixos) {
        super(placa);
        this.eixos = eixos;
    }

    @Override
    public double calcularPedagio() {
        return eixos * valorPorEixo;
    }

    public static double getValorporeixo() {
        return valorPorEixo;
    }

    public int getEixos() {
        return eixos;
    }
}
