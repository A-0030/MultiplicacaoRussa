import java.util.Scanner;

public class MultiplicacaoRussa {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o multiplicando: ");
        int multiplicando = scanner.nextInt();

        System.out.print("Digite o multiplicador: ");
        int multiplicador = scanner.nextInt();

        int soma = 0;

        System.out.println("\n+----------------+----------------+--------+");
        System.out.printf("| %-14s | %-14s | %-6s |%n", "Multiplicando", "Multiplicador", "Soma");
        System.out.println("+----------------+----------------+--------+");

        while (multiplicando >= 1) {

            if (multiplicando % 2 != 0) {
                soma += multiplicador;
                System.out.printf("| %-14d | %-14d | %-6d | *ímpar%n", multiplicando, multiplicador, soma);
            } else {
                System.out.printf("| %-14d | %-14d | %-6s |%n", multiplicando, multiplicador, "-");
            }

            multiplicando /= 2;

            multiplicador *= 2;
        }

        System.out.println("+----------------+----------------+--------+");

        System.out.println("\nResultado: " + soma);

        scanner.close();
    }
}