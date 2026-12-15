public class Bruxo extends Personagem {

    private int poderMagico;

    public Bruxo(String nome, int nivel, int poderMagico) {
        super(nome, nivel, 40 + nivel * 10, 4);
        if (poderMagico < 1 || poderMagico > 10) {
            throw new IllegalArgumentException("Poder magico deve estar entre 1 e 10.");
        }
        this.poderMagico = poderMagico;
    }

    public int getPoderMagico() {
        return poderMagico;
    }

    @Override
    public int calcularDano() {
        return getNivel() * 2 + poderMagico * 4;
    }

    public int curar() {
        return recuperarVida(poderMagico * 5);
    }
}
