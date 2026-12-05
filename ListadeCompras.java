import java.util.ArrayList;
import java.util.Scanner;

public class ListadeCompras {
    static ArrayList<String> compras = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);
    
    public static void adicionarCompras() {
        System.out.println("Qual compra deseja adicionar: ");
        String compra = scanner.nextLine();

        compras.add(compra);

        System.out.println("Compra adicionada com sucesso");
    }

    public static void removerCompras() {
        listarCompras();

        if(compras.isEmpty()) {
            return;
        }

        System.out.println("Digite o numero da compra qual compra deseja remover: ");
        int numero = scanner.nextInt();
        scanner.nextLine();

        if(numero > 0 && numero <= compras.size()) {
            compras.remove(numero -1);
            System.out.println("Compra removida com sucesso");
        } else {
            System.out.println("Numero invalido");
        }
    }

    public static void listarCompras() {
        if (compras.isEmpty()) {
            System.out.println("Nenhuma compra registrada");
            return;
        }

        System.out.println("\n === COMPRAS ===");

        for ( int i = 0; i < compras.size(); i++) {
            System.out.println((i + 1) + "-" + compras.get(i)) ;
        }
    }

    public static void main(String [] args) {

        int opcao;

        do {
            System.out.println(" === LISTA DE COMPRAS === ");
            System.out.println("Bem-vindo ao sistema de gerenciamento de lista de compras o que deseja fazer?");
            System.out.println("1 - Adicionar");
            System.out.println("2 - Remover");
            System.out.println("3 - listar");
            System.out.println("4 - Sair");
            System.out.println("Escolha: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch(opcao) {
                case 1:
                    adicionarCompras();
                    break;
                case 2:
                    removerCompras();
                    break;
                case 3:
                    listarCompras();
                    break;
                case 4:
                    System.out.println("Programa encerrado");
                    break;

                    default:
                        System.out.println("Opcao invalia");
            }
        } while(opcao != 4);

        scanner.nextLine();

    }
    
}
