import java.util.Scanner;

public class SistemaRPG {

    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        Arena arena = new Arena();
        int opcao;

        do {
            mostrarMenu();
            opcao = lerInteiro(ler, "Opção: ");

            switch (opcao) {
                case 1:
                    cadastrarPersonagem(ler, arena);
                    break;
                case 2:
                    arena.listar();
                    break;
                case 3:
                    buscarPersonagem(ler, arena);
                    break;
                case 4:
                    atacar(ler, arena);
                    break;
                case 5:
                    arena.relatorio();
                    break;
                case 6:
                    arena.listarTodos();
                    break;
                case 7:
                    excluirPersonagem(ler, arena);
                    break;
                case 0:
                    System.out.println("Saindo da arena.");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }

    private static void mostrarMenu() {
        System.out.println("===== ARENA RPG =====");
        System.out.println("1 - Cadastrar personagem");
        System.out.println("2 - Listar personagens na arena");
        System.out.println("3 - Buscar personagem pelo nome");
        System.out.println("4 - Atacar");
        System.out.println("5 - Relatório da batalha");
        System.out.println("6 - Listar todos os personagens");
        System.out.println("7 - Excluir personagem");
        System.out.println("0 - Sair");
    }

    private static void cadastrarPersonagem(Scanner scanner, Arena arena) {
        if (arena.estaCheia()) {
            System.out.println("Arena lotada.");
            return;
        }

        System.out.println("Classe:");
        System.out.println("1 - Guerreiro");
        System.out.println("2 - Bruxo");
        System.out.println("3 - Arqueiro");
        System.out.println("4 - Dragões");
        int classe = lerInteiroNoIntervalo(scanner, "Escolha a classe: ", 1, 4);

        String nome;
        do {
            nome = lerTexto(scanner, "Nome: ");
            if (nome.isEmpty()) {
                System.out.println("O nome não pode ficar vazio.");
            } else if (arena.nomeJaCadastrado(nome)) {
                System.out.println("Já existe um personagem com esse nome.");
                return;
            }
        } while (nome.isEmpty());

        int nivel = lerInteiroNoIntervalo(scanner, "Nível (1 a 10): ", 1, 10);
        int atributo = lerInteiroNoIntervalo(scanner, "Atributo próprio (1 a 10): ", 1, 10);
        Personagem personagem;

        switch (classe) {
            case 1:
                personagem = new Guerreiro(nome, nivel, atributo);
                break;
            case 2:
                personagem = new Bruxo(nome, nivel, atributo);
                break;
            case 3:
                personagem = new Arqueiro(nome, nivel, atributo);
                break;
            default:
                personagem = new Dragões(nome, nivel, atributo);
                break;
        }

        arena.cadastrar(personagem);
    }

    private static void buscarPersonagem(Scanner scanner, Arena arena) {
        String nome = lerTexto(scanner, "Nome do personagem: ");
        int indice = arena.buscar(nome);
        if (indice == -1) {
            System.out.println("Personagem não encontrado.");
            return;
        }

        System.out.println("Lugar " + (indice + 1) + ": " + arena.getPersonagem(indice));
    }

    private static void excluirPersonagem(Scanner scanner, Arena arena) {
        String nome = lerTexto(scanner, "Nome do personagem a ser excluído: ");
        arena.excluir(nome);
    }

    private static void atacar(Scanner scanner, Arena arena) {
        String nomeAtacante = lerTexto(scanner, "Nome do atacante: ");
        String nomeAlvo = lerTexto(scanner, "Nome do alvo: ");
        arena.atacar(nomeAtacante, nomeAlvo);
    }

    private static String lerTexto(Scanner scanner, String mensagem) {
        System.out.print(mensagem);
        return scanner.nextLine().trim();
    }

    private static int lerInteiroNoIntervalo(Scanner scanner, String mensagem, int minimo, int maximo) {
        int valor;
        do {
            valor = lerInteiro(scanner, mensagem);
            if (valor < minimo || valor > maximo) {
                System.out.println("Informe um valor entre " + minimo + " e " + maximo + ".");
            }
        } while (valor < minimo || valor > maximo);
        return valor;
    }

    private static int lerInteiro(Scanner scanner, String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String entrada = scanner.nextLine().trim();
            try {
                return Integer.parseInt(entrada);
            } catch (NumberFormatException erro) {
                System.out.println("Digite um número inteiro válido.");
            }
        }
    }
}
