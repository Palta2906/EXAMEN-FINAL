import java.util.Scanner;

public class TrianguloHueco {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n;

        do {
            System.out.print("Ingrese la altura N (N >= 4): ");
            n = scanner.nextInt();
            if (n < 4) {
                System.out.println("La altura debe ser mayor o igual a 4. Intente nuevamente.");
            }
        } while (n < 4);

        for (int fila = 1; fila <= n; fila++) {
            for (int col = 1; col <= fila; col++) {
                // Borde izquierdo (col == 1), borde inferior (fila == n) o hipotenusa (col == fila)
                if (col == 1 || fila == n || col == fila) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }

        scanner.close();
    }
}