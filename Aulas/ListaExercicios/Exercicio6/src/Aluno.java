import java.util.Scanner;

public class Aluno {
    private String nome;
    private double media;

    public Aluno(String nome, double media) {
        this.nome = nome;
        this.media = media;
    }

    public String getNome() {
        return nome;
    }

    public double getMedia() {
        return media;
    }

    static int buscarPorNome(Aluno[] alunos, String nome) {
        for (int i = 0; i < alunos.length; i++) {
            if (alunos[i].getNome().equals(nome)) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        Aluno[] alunos = {
                new Aluno("Luiz", 8.5),
                new Aluno("Patrícia", 5.5),
                new Aluno("Severino", 7.25),
                new Aluno("Jackson", 9.0)
        };

        try (Scanner ler = new Scanner(System.in)) {
            while (true) {
                System.out.print("Digite um nome para buscar: ");
                String nome = ler.nextLine();
                if (nome.isEmpty()) {
                    break;
                }

                int posicao = buscarPorNome(alunos, nome);
                if (posicao != -1) {
                    System.out.println(alunos[posicao].getNome() + " | média: " + alunos[posicao].getMedia());
                } else {
                    System.out.println(nome + ": aluno não encontrado.");
                }
            }
        }
    }
}
