public class TestePedagio {
    public static void main(String[] args) {
        Veiculo[] veiculos = new Veiculo[5];
        veiculos[0] = new Carro("LCD2G20");
        veiculos[1] = new Caminhao("FTD5G34", 4);
        veiculos[2] = new Moto("LSA7645");
        veiculos[3] = new Caminhao("LKJ4956", 6);
        veiculos[4] = new Moto("DUU3214");

        double totalArrecadado = 0.0;

        System.out.println("=== Passagens no Pedágio ===");
        for (int i = 0; i < veiculos.length; i++) {
            System.out.println(veiculos[i]);
            totalArrecadado += veiculos[i].calcularPedagio();
        }
        System.out.printf("%nTotal arrecadado: R$ %.2f", totalArrecadado);
    }

}
