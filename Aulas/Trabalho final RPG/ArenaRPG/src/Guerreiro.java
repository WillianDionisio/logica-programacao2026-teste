public class Guerreiro extends Personagem {

    private int forca;

    public Guerreiro(String nome, int nivel, int forca) {
        super(nome, nivel, 60 + nivel * 10, 8);
        if (forca < 1 || forca > 10) {
            throw new IllegalArgumentException("Forca deve estar entre 1 e 10.");
        }
        this.forca = forca;
    }

    public int getForca() {
        return forca;
    }

    @Override
    public int calcularDano() {
        return getNivel() * 2 + forca * 3;
    }
}
