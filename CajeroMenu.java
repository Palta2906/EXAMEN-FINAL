import java.util.Locale;
import java.util.Scanner;

public class CajeroMenu {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);
        double saldo = 1000.00;
        int operacionesExitosas = 0;
        int opcion = 0;

        while (opcion != 4) {
            System.out.println("\n--- CAJERO AUTOMÁTICO ---");
            System.out.println("[1] Consultar saldo");
            System.out.println("[2] Depositar dinero");
            System.out.println("[3] Retirar dinero");
            System.out.println("[4] Salir");
            System.out.print("Opción: ");
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    System.out.printf(Locale.US, "Saldo disponible: S/ %.2f%n", saldo);
                    operacionesExitosas++;
                    break;

                case 2:
                    System.out.print("Monto a depositar: ");
                    double deposito = scanner.nextDouble();
                    if (deposito > 0) {
                        saldo += deposito;
                        operacionesExitosas++;
                        System.out.println("-> Depósito exitoso.");
                    } else {
                        System.out.println("-> Monto inválido. Debe ser mayor a 0.");
                    }
                    break;

                case 3:
                    System.out.print("Monto a retirar: ");
                    double retiro = scanner.nextDouble();
                    if (retiro <= 0) {
                        System.out.println("-> Monto inválido. Debe ser mayor a 0.");
                    } else if (retiro > saldo) {
                        System.out.println("-> Saldo insuficiente para realizar el retiro.");
                    } else {
                        saldo -= retiro;
                        operacionesExitosas++;
                        System.out.println("-> Retiro exitoso.");
                    }
                    break;

                case 4:
                    System.out.printf(Locale.US,
                            "-> Sesión finalizada. Operaciones: %d | Saldo final: S/ %.2f%n",
                            operacionesExitosas, saldo);
                    break;

                default:
                    System.out.println("-> Opción no válida. Elija entre 1 y 4.");
                    break;
            }
        }

        scanner.close();
    }
}