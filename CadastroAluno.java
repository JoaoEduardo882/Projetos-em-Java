import java.util.ArrayList;
import java.util.Scanner;

public class CadastroAluno {
    static ArrayList<String> alunos = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);

    public static void adicionarAluno() {
        System.out.println("Qual aluno deseja adicionar?");
        String aluno = scanner.nextLine();

        alunos.add(aluno);

        System.out.println("Aluno adicionado com sucesso");
    }

    public static void removerAluno() {
        listarAluno();

        if(alunos.isEmpty()) {
            return;
        }

        System.out.println("Digite o numero do aluno que deseja remover: ");
        int numero = scanner.nextInt();
        scanner.nextLine();

        if (numero > 0 && numero <= alunos.size()) {
            alunos.remove(numero -1);
            System.out.println("Aluno removido comm sucesso");
        } else{
             System.out.println("Numero invalido");
        } 
    }

    public static void listarAluno() {
        if(alunos.isEmpty()) {
            System.out.println("Nenhum aluno cadastrado");
            return;
        }

        System.out.println("=== LISTA DE ALUNOS ===");

        for(int i = 0; i < alunos.size(); i++) {
            System.out.println((i + 1) + "-" + alunos.get(i));
        }
    }

    public static void main(String[] args) {
        
        int opcao;

        do {
            System.out.println("=== LISTA DE ALUNOS ===");
            System.out.println("Bem-vindo ao sistema de gerenciamento de lista de alunos o que deseja fazer?");
            System.out.println("1 - Adicionar");
            System.out.println("2 - Remover");
            System.out.println("3 - Listar");
            System.out.println("4 - Sair");
            System.out.println("Escolha: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch(opcao) {
                case 1 :
                    adicionarAluno();
                    break;
                case 2:
                    removerAluno();
                    break;
                case 3:
                    listarAluno();
                    break;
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
