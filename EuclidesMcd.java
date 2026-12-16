import java.util.Scanner;

public class EuclidesMcd {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int a, b;

        do {
            System.out.print("Primer número: ");
            a = scanner.nextInt();
            if (a <= 0) {
                System.out.println("Ingrese un número entero positivo mayor que 0.");
            }
        } while (a <= 0);

        do {
            System.out.print("Segundo número: ");
            b = scanner.nextInt();
            if (b <= 0) {
                System.out.println("Ingrese un número entero positivo mayor que 0.");
            }
        } while (b <= 0);

        int numA = a;
        int numB = b;

        while (numB != 0) {
            int residuo = numA % numB;
            numA = numB;
            numB = residuo;
        }

        System.out.println("El Máximo Común Divisor (MCD) es: " + numA);

        scanner.close();
    }
}