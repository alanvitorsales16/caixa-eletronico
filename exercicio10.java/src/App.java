import java.util.Scanner;

public class Exercicio10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double saldo = 1000.0;
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n=== CAIXA ELETRÔNICO ===");
            System.out.println("1 - Depositar");
            System.out.println("2 - Sacar");
            System.out.println("3 - Consultar saldo");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    System.out.print("Valor do depósito: R$ ");
                    double deposito = sc.nextDouble();
                    if (deposito > 0) {
                        saldo += deposito;
                        System.out.printf("Novo saldo: R$ %.2f%n", saldo);
                    } else {
                        System.out.println("Valor inválido.");
                    }
                    break;

                case 2:
                    System.out.print("Valor do saque: R$ ");
                    double saque = sc.nextDouble();
                    if (saque > saldo) {
                        System.out.printf("Saldo insuficiente. Saldo: R$ %.2f%n", saldo);
                    } else if (saque <= 0) {
                        System.out.println("Valor inválido.");
                    } else {
                        saldo -= saque;
                        System.out.printf("Novo saldo: R$ %.2f%n", saldo);
                    }
                    break;

                case 3:
                    System.out.printf("Saldo atual: R$ %.2f%n", saldo);
                    break;

                case 0:
                    System.out.println("Obrigado. Até logo!");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }
        }

        sc.close();
    }
}