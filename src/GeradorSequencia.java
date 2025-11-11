import java.util.Scanner;

public class GeradorSequencia {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("GERADOR DE SEQUÊNCIA");

        System.out.print("Valor inicial: ");
        int valorInicial = scanner.nextInt();

        System.out.print("Valor do incremento: ");
        int incremento = scanner.nextInt();

        scanner.close();

        int numeroAtual = valorInicial;

        StringBuilder sequencia = new StringBuilder();

        while (numeroAtual <= 100) {

            sequencia.append(numeroAtual);

            if (numeroAtual + incremento <= 100) {
                sequencia.append(", ");
            }

            numeroAtual += incremento;
        }
        System.out.println("Sequência:");
        System.out.println(sequencia.toString());
    }
}
