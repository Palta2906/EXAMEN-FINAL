import java.util.Locale;
import java.util.Scanner;

public class CajaRegistradora {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);
        double subtotal = 0.0;

        while (true) {
            System.out.print("Precio producto (0 para salir): ");
            double precio = scanner.nextDouble();

            if (precio == 0.0) {
                break;
            }

            if (precio < 0.0) {
                System.out.println("El precio no puede ser negativo. Intente nuevamente.");
                continue;
            }

            int cantidad;
            do {
                System.out.print("Cantidad: ");
                cantidad = scanner.nextInt();
                if (cantidad <= 0) {
                    System.out.println("La cantidad debe ser mayor que 0.");
                }
            } while (cantidad <= 0);

            subtotal += precio * cantidad;
        }

        double descuento = (subtotal > 200.0) ? subtotal * 0.10 : 0.0;
        double totalPagar = subtotal - descuento;

        System.out.printf(Locale.US,
                "Subtotal: S/ %.2f | Descuento (10%%): S/ %.2f | Total a pagar: S/ %.2f%n",
                subtotal, descuento, totalPagar);

        scanner.close();
    }
}