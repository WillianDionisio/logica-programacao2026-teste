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

    public static void main(String[] args) {
        Aluno[] alunos = {
                new Aluno("Luiz", 8.5),
                new Aluno("Patrícia", 5.5),
                new Aluno("Severino", 7.25),
                new Aluno("Jackson", 9.0)

        };
        for (int i = 0; i < alunos.length; i++) {
            System.out.println(alunos[i].getNome() + " | média: " + alunos[i].getMedia());
        }
    }
}
