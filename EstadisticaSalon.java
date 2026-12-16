import java.util.Locale;
import java.util.Scanner;

public class EstadisticaSalon {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);

        System.out.print("Cantidad de estudiantes: ");
        int n = scanner.nextInt();

        if (n <= 0) {
            System.out.println("La cantidad de estudiantes debe ser mayor que 0.");
            scanner.close();
            return;
        }

        double sumaNotas = 0.0;
        double mayorNota = -1.0;
        double menorNota = 21.0;
        int aprobados = 0;

        for (int i = 1; i <= n; i++) {
            double nota;
            do {
                System.out.print("Ingrese nota del estudiante " + i + " (0 a 20): ");
                nota = scanner.nextDouble();
                if (nota < 0.0 || nota > 20.0) {
                    System.out.println("Nota inválida. Ingrese un valor entre 0 y 20.");
                }
            } while (nota < 0.0 || nota > 20.0);

            sumaNotas += nota;

            if (nota > mayorNota) {
                mayorNota = nota;
            }
            if (nota < menorNota) {
                menorNota = nota;
            }
            if (nota >= 10.5) {
                aprobados++;
            }
        }

        double promedio = sumaNotas / n;
        double porcentajeAprobados = (aprobados * 100.0) / n;

        System.out.printf(Locale.US,
                "Promedio: %.2f | Mayor: %.2f | Menor: %.2f | Aprobados: %.1f%%%n",
                promedio, mayorNota, menorNota, porcentajeAprobados);

        scanner.close();
    }
}