import java.util.Scanner;

public class ConjeturaCollatz {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        long n;

        do {
            System.out.print("Número inicial: ");
            n = scanner.nextLong();
            if (n <= 1) {
                System.out.println("El número inicial debe ser mayor que 1. Intente nuevamente.");
            }
        } while (n <= 1);

        long actual = n;
        int pasos = 0;

        System.out.print("Secuencia: " + actual);

        while (actual != 1) {
            if (actual % 2 == 0) {
                actual = actual / 2;
            } else {
                actual = actual * 3 + 1;
            }
            pasos++;
            System.out.print(" -> " + actual);
        }

        System.out.println();
        System.out.println("Total de pasos: " + pasos);

        scanner.close();
    }
}