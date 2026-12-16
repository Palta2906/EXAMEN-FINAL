import java.util.Scanner;

public class AnalizadorDivisores {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n;

        do {
            System.out.print("Ingrese un número entero (> 1): ");
            n = scanner.nextInt();
            if (n <= 1) {
                System.out.println("El número debe ser mayor que 1. Intente nuevamente.");
            }
        } while (n <= 1);

        int contadorDivisores = 0;
        System.out.print("Divisores de " + n + ": ");

        for (int i = 1; i <= n; i++) {
            if (n % i == 0) {
                System.out.print(i + " ");
                contadorDivisores++;
            }
        }

        String clasificacion = (contadorDivisores == 2) ? "Número primo" : "Número compuesto";

        System.out.println();
        System.out.println("Total de divisores: " + contadorDivisores + " | Clasificación: " + clasificacion);

        scanner.close();
    }
}