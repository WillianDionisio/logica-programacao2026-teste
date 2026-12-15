import java.util.ArrayList;

public class Arena {
    private final Personagem[] lugares = new Personagem[10];
    private final ArrayList<Personagem> personagensCadastrados = new ArrayList<>();
    private int totalDano, derrotadosGuerreiro, derrotadosBruxo, derrotadosArqueiro, derrotadosDragoes;

    public int buscar(String nome) {
        if (nome == null) return -1;
        for (int i = 0; i < lugares.length; i++) {
            Personagem personagem = lugares[i];
            if (personagem != null && personagem.getNome().equalsIgnoreCase(nome.trim())) return i;
        }
        return -1;
    }

    public boolean estaCheia() {
        for (Personagem lugar : lugares) if (lugar == null) return false;
        return true;
    }

    public boolean nomeJaCadastrado(String nome) {
        if (nome == null) return false;
        for (Personagem personagem : personagensCadastrados) {
            if (personagem.getNome().equalsIgnoreCase(nome.trim())) return true;
        }
        return false;
    }

    public void cadastrar(Personagem personagem) {
        if (personagem == null) throw new IllegalArgumentException("O personagem não pode ser nulo.");
        if (nomeJaCadastrado(personagem.getNome())) {
            System.out.println("Já existe um personagem com esse nome.");
            return;
        }
        for (int i = 0; i < lugares.length; i++) {
            if (lugares[i] == null) {
                lugares[i] = personagem;
                personagensCadastrados.add(personagem);
                System.out.println(personagem.getNome() + " cadastrado na posição " + (i + 1) + ".");
                System.out.println();
                return;
            }
        }
        System.out.println("Arena lotada.");
    }

    public void excluir(String nome) {
        if (nome != null) {
            String nomeProcurado = nome.trim();
            for (int i = 0; i < personagensCadastrados.size(); i++) {
                Personagem personagem = personagensCadastrados.get(i);
                if (personagem.getNome().equalsIgnoreCase(nomeProcurado)) {
                    personagensCadastrados.remove(i);
                    for (int j = 0; j < lugares.length; j++) {
                        if (lugares[j] == personagem) {
                            lugares[j] = null;
                            break;
                        }
                    }
                    System.out.println(personagem.getNome() + " foi excluído do cadastro.");
                    return;
                }
            }
        }
        System.out.println("Personagem não encontrado.");
    }

    public void listar() {
        boolean arenaVazia = true;
        for (int i = 0; i < lugares.length; i++) if (lugares[i] != null) {
            System.out.println("Lugar " + (i + 1) + ": " + lugares[i]);
            arenaVazia = false;
        }
        if (arenaVazia) System.out.println("A arena está vazia.");
    }

    public void listarTodos() {
        if (personagensCadastrados.isEmpty()) {
            System.out.println("Nenhum personagem cadastrado.");
            return;
        }

        imprimirClasse("Guerreiros", Guerreiro.class);
        imprimirClasse("Bruxos", Bruxo.class);
        imprimirClasse("Arqueiros", Arqueiro.class);
        imprimirClasse("Dragões", Dragões.class);
    }

    private void imprimirClasse(String titulo, Class<? extends Personagem> classe) {
        ArrayList<Personagem> personagensDaClasse = new ArrayList<>();
        for (Personagem personagem : personagensCadastrados) {
            if (classe.isInstance(personagem)) personagensDaClasse.add(personagem);
        }

        System.out.println("=== " + titulo + " ===");
        if (personagensDaClasse.isEmpty()) {
            System.out.println("Nenhum cadastrado.");
            return;
        }
        for (Personagem personagem : personagensDaClasse) {
            System.out.println(personagem);
        }
    }

    public Personagem getPersonagem(int indice) {
        if (indice < 0 || indice >= lugares.length) throw new IndexOutOfBoundsException("Lugar fora da arena.");
        return lugares[indice];
    }

    public void atacar(String nomeAtacante, String nomeAlvo) {
        int indiceAtacante = buscar(nomeAtacante), indiceAlvo = buscar(nomeAlvo);
        if (indiceAtacante == -1 || indiceAlvo == -1) {
            System.out.println("Personagem não encontrado.");
            return;
        }
        if (indiceAtacante == indiceAlvo) {
            System.out.println("Um personagem não pode atacar a si mesmo.");
            return;
        }

        Personagem atacante = lugares[indiceAtacante];
        Personagem alvo = lugares[indiceAlvo];
        int danoBase = atacante.calcularDano();
        int danoFinal = Math.max(1, danoBase - alvo.getDefesa());
        int vidaAntes = alvo.getVida();
        alvo.receberDano(danoFinal);
        totalDano += vidaAntes - alvo.getVida();
        System.out.println("Dano do atacante: " + danoBase + "; defesa do alvo: " + alvo.getDefesa()
                + "; dano final: " + danoFinal + ".");
        System.out.println("Vida de " + alvo.getNome() + ": " + vidaAntes + " -> " + alvo.getVida() + ".");
        if (alvo.getVida() == 0) {
            registrarDerrota(alvo);
            lugares[indiceAlvo] = null;
            System.out.println(alvo.getNome() + " foi derrotado e saiu da arena.");
        }
    }

    public void relatorio() {
        int personagensNaArena = 0;
        for (Personagem lugar : lugares) if (lugar != null) personagensNaArena++;
        System.out.println("===== RELATÓRIO DA BATALHA =====");
        System.out.println("Total de dano causado: " + totalDano);
        System.out.println("Guerreiros derrotados: " + derrotadosGuerreiro);
        System.out.println("Bruxos derrotados: " + derrotadosBruxo);
        System.out.println("Arqueiros derrotados: " + derrotadosArqueiro);
        System.out.println("Dragões derrotados: " + derrotadosDragoes);
        System.out.println("Personagens na arena: " + personagensNaArena);
        System.out.println("Lugares livres: " + (lugares.length - personagensNaArena));
    }

    private void registrarDerrota(Personagem personagem) {
        if (personagem instanceof Guerreiro) derrotadosGuerreiro++;
        else if (personagem instanceof Bruxo) derrotadosBruxo++;
        else if (personagem instanceof Arqueiro) derrotadosArqueiro++;
        else if (personagem instanceof Dragões) derrotadosDragoes++;
    }
}
