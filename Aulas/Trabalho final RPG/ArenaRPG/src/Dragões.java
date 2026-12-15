public class Dragões extends Personagem {

    private int furia;

    public Dragões(String nome, int nivel, int furia) {
        super(nome, nivel, 110 + nivel * 10, 6);
        if (furia < 1 || furia > 10) {
            throw new IllegalArgumentException("Furia deve estar entre 1 e 10.");
        }
        this.furia = furia;
    }

    public int getFuria() {
        return furia;
    }

    @Override
    public int calcularDano() {
        int dano = getNivel() * 2 + furia * 3;
        if (getVida() < getVidaInicial() / 2.0) {
            dano *= 2;
        }
        return dano;
    }

    public int curar() {
        return recuperarVida(furia * 2);
    }
}
