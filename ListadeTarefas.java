import java.util.ArrayList;
import java.util.Scanner;

public class ListadeTarefas {
    static ArrayList<String> tarefas = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);
    
    public static void adicionar() {
            System.out.println("Digite a tarefa que deseja adicionar: ");
            String tarefa = scanner.nextLine();

            tarefas.add(tarefa);

            System.out.println("Tarefa adicionada com sucesso!");
        }

    public static void remover() {
        listar();

        if (tarefas.isEmpty()) {
            return;

        }

        System.out.println("Digite o numero da tarefa que deseja remover: ");
            int numero = scanner.nextInt();
            scanner.nextLine();

            if (numero > 0 && numero <= tarefas.size()) {
                tarefas.remove(numero -1);
                System.out.println("Tarefa removida com sucesso");
            } else {
                System.out.println("Numero invalido");
            }
    }

    public static void listar() {
        if (tarefas.isEmpty()) {
            System.out.println("Nenhuma tarefa cadastrada");
            return;
        }

        System.out.println("\n === TAREFAS === \n");

        for (int i = 0; i < tarefas.size(); i++) {
            System.out.println((i + 1) + " - " + tarefas.get(i)) ;
        }

    }

    public static void main(String[] args) {

        int opcao;

        do {
            System.out.println("=== LISTA DE TAREFAS ===");
            System.out.println("Bem-vindo ao gerenciador de lista de tarefas o que deseja fazer?");
            System.out.println("1 - Adicionar");
            System.out.println("2 - Remover");
            System.out.println("3 - Listar");
            System.out.println("4 - Sair");
            System.out.print("Escolha:");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    adicionar();
                    break;
                case 2:
                    remover();
                    break;
                case 3:
                    listar();
                    break;
                case 4:
                    System.out.println("Programa encerrado!");
                    break;

                default:
                    System.out.println("Opcao invalida");
            }
        } while (opcao != 4);

        scanner.close();

    }
    
}
