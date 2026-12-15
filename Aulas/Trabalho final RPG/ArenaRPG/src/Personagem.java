public class Personagem {

    private String nome;
    private int vida;
    private int nivel;
    private int vidaInicial;
    private int defesa;

    public Personagem(String nome, int nivel, int vidaInicial, int defesa) {
        this.nome = nome;
        this.nivel = nivel;
        this.vidaInicial = vidaInicial;
        this.vida = vidaInicial;
        this.defesa = defesa;
    }

    public String getNome() {
        return nome;
    }

    public int getVida() {
        return vida;
    }

    public int getNivel() {
        return nivel;
    }

    public int getVidaInicial() {
        return vidaInicial;
    }

    public int getDefesa() {
        return defesa;
    }

    public int calcularDano() {
        return 0;
    }

    public void receberDano(int dano) {
        vida = Math.max(0, vida - dano);
    }

    protected int recuperarVida(int quantidade) {
        int vidaAnterior = vida;
        vida = Math.min(vidaInicial, vida + quantidade);
        return vida - vidaAnterior;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "{nome='" + nome + "', nivel=" + nivel
                + ", vida=" + vida + ", vidaInicial=" + vidaInicial + ", defesa=" + defesa + "}";
    }
}
