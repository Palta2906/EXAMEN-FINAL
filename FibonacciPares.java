import java.util.Scanner;

public class FibonacciPares {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n;

        do {
            System.out.print("Cantidad de términos (N): ");
            n = scanner.nextInt();
            if (n < 2) {
                System.out.println("Ingrese un número entero N mayor o igual a 2.");
            }
        } while (n < 2);

        long primero = 0;
        long segundo = 1;
        long sumaPares = 0;

        System.out.print("Serie: ");

        for (int i = 1; i <= n; i++) {
            long terminoActual;
            if (i == 1) {
                terminoActual = primero;
            } else if (i == 2) {
                terminoActual = segundo;
            } else {
                terminoActual = primero + segundo;
                primero = segundo;
                segundo = terminoActual;
            }

            System.out.print(terminoActual + (i < n ? " " : ""));

            if (terminoActual % 2 == 0) {
                sumaPares += terminoActual;
            }
        }

        System.out.println();
        System.out.println("Suma de términos pares: " + sumaPares);

        scanner.close();
    }
}