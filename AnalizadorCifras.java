import java.util.Scanner;

public class AnalizadorCifras {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        long n;

        do {
            System.out.print("Ingrese un entero positivo: ");
            n = scanner.nextLong();
            if (n <= 0) {
                System.out.println("El número debe ser un entero positivo mayor que 0.");
            }
        } while (n <= 0);

        long temp = n;
        int pares = 0;
        int impares = 0;
        int mayorDigito = 0;

        while (temp > 0) {
            int digito = (int) (temp % 10);

            if (digito % 2 == 0) {
                pares++;
            } else {
                impares++;
            }

            if (digito > mayorDigito) {
                mayorDigito = digito;
            }

            temp /= 10;
        }

        System.out.println("Dígitos pares: " + pares + " | Dígitos impares: " + impares + " | Dígito mayor: " + mayorDigito);

        scanner.close();
    }
}