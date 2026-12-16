import java.util.Scanner;

public class SerieAlternada {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese la cantidad de términos (N): ");
        int n = scanner.nextInt();

        long suma = 0;
        StringBuilder desarrollo = new StringBuilder();

        for (int i = 1; i <= n; i++) {
            long potencia = (long) i * i;

            if (i % 2 != 0) {
                // Posición impar: se suma
                suma += potencia;
                desarrollo.append(i == 1 ? "+" + potencia : " + " + potencia);
            } else {
                // Posición par: se resta
                suma -= potencia;
                desarrollo.append(" - " + potencia);
            }
        }

        System.out.println("Desarrollo: " + desarrollo.toString());
        System.out.println("Resultado total de la serie: " + suma);

        scanner.close();
    }
}