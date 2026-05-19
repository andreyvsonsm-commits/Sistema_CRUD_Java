import java.util.ArrayList;
import java.util.Scanner;

class Pessoa {
    private String nome;
    private int idade;

    Pessoa(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    void falar() {
        System.out.println("Nome: " + nome + " | Idade: " + idade);
    }
}

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ArrayList<Pessoa> pessoas = new ArrayList<>();

        while (true) {

            System.out.println("\n1 - Cadastrar");
            System.out.println("2 - Listar");
            System.out.println("3 - Remover");
            System.out.println("4 - Sair");
            System.out.print("Escolha: ");

            int opcao = scanner.nextInt();
            scanner.nextLine();

            if (opcao == 1) {
                System.out.print("Nome: ");
                String nome = scanner.nextLine();

                System.out.print("Idade: ");
                int idade = scanner.nextInt();
                scanner.nextLine();

                pessoas.add(new Pessoa(nome, idade));

            } else if (opcao == 2) {

                if (pessoas.isEmpty()) {
                    System.out.println("Lista vazia");
                } else {
                    int i = 0;
                    for (Pessoa p : pessoas) {
                        System.out.println("[" + i + "]");
                        p.falar();
                        i++;
                    }
                }

            } else if (opcao == 3) {

                System.out.print("Digite o índice: ");
                int index = scanner.nextInt();
                scanner.nextLine();

                if (index >= 0 && index < pessoas.size()) {
                    pessoas.remove(index);
                    System.out.println("Removido!");
                } else {
                    System.out.println("Índice inválido");
                }

            } else if (opcao == 4) {
                break;
            }
        }

        scanner.close();
    }
}