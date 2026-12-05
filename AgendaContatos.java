import java.util.ArrayList;
import java.util.Scanner;


public class AgendaContatos {
    static ArrayList<String> contatos = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);

    public static void adicionarContato() {
        System.out.println("Qual contato deseja adicionar?");
        String contato = scanner.nextLine();

        contatos.add(contato);

        System.out.println("Contato adicionado com sucesso");
    }

    public static void removerContato() {
        listarContatos();

        if(contatos.isEmpty()) {
            return;
        }

        System.out.println("Digite o numero do contato que deseja remover: ");
        int numero = scanner.nextInt();
        scanner.nextLine();

        if(numero > 0 && numero <= contatos.size()) {
            contatos.remove(numero -1);
            System.out.println("Contato removido com sucesso");
        } else {
            System.out.println("Numero invalido");
        }
        
    }

    public static void listarContatos() {
        if(contatos.isEmpty()) {
            System.out.println("Nenhum contato registrado");
            return;
        }

        System.out.println("=== LISTA DE CONTATOS ===");

        for (int i = 0; i < contatos.size(); i++) {
            System.out.println((i + 1 ) + "-" + contatos.get(i));
        }
    }

    public static void main(String[] args) {

        int opcao;

        do {
            System.out.println("=== LISTA DE CONTATOS ===");
            System.out.println("Bem-vindo ao sistema de gerenciamento de lista de contatos o que deseja fazer?");
            System.out.println("1 - Adicionar");
            System.out.println("2 - Remover");
            System.out.println("3 - Listar");
            System.out.println("4 - Sair");
            System.out.println("Escolha: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch(opcao) {
                case 1 :
                    adicionarContato();
                    break;
                case 2:
                    removerContato();
                    break;
                case 3:
                    listarContatos();
                case 4:
                    System.out.println("Programa encerrado");
                    break;

                    default:
                        System.out.println("Opcao invalida");
            }
        } while (opcao != 4);

        scanner.nextLine();

    }
    
}
