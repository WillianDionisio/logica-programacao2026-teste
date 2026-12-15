public class Arqueiro extends Personagem {

    private int precisao;

    public Arqueiro(String nome, int nivel, int precisao) {
        super(nome, nivel, 50 + nivel * 10, 3);
        if (precisao < 1 || precisao > 10) {
            throw new IllegalArgumentException("Precisao deve estar entre 1 e 10.");
        }
        this.precisao = precisao;
    }

    public int getPrecisao() {
        return precisao;
    }

    @Override
    public int calcularDano() {
        return getNivel() * 3 + precisao * 3;
    }
}
